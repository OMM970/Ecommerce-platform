package usermanagement.usermanagementservice.Service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.keycloak.admin.client.KeycloakBuilder;
import org.keycloak.representations.idm.ClientRepresentation;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.RoleRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import usermanagement.usermanagementservice.Config.KeycloakConfig;
import usermanagement.usermanagementservice.Entity.UserEntity;
import usermanagement.usermanagementservice.Enums.RoleEnum;
import usermanagement.usermanagementservice.Mapper.User_Mapper;
import usermanagement.usermanagementservice.Repository.User_Repo;
import usermanagement.usermanagementservice.RequestDto.Requestdto;
import usermanagement.usermanagementservice.ResponseDto.ResponseDto;
import org.keycloak.admin.client.Keycloak;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class ServiceImpl implements User_service {
    private final User_Repo user_Repo;
    private final User_Mapper user_Mapper;
    private final Keycloak keycloak;


    @Value("${keycloak.realm}")
    private String realm;

    @Override
    public String create(Requestdto requestdto) {
        if (user_Repo.existsByEmailOrPhoneNumber(requestdto.getEmail(), requestdto.getPhoneNumber())) {
            return "User already exists";
        }

        try {

            UserRepresentation user = new UserRepresentation();
            user.setUsername(requestdto.getEmail());
            user.setEmail(requestdto.getEmail());
            user.setFirstName(requestdto.getName());
            user.setEnabled(true);

            Map<String, List<String>> attributes = new HashMap<>();
            attributes.put("phoneNumber", List.of(requestdto.getPhoneNumber()));
            attributes.put("address", List.of(requestdto.getAddress()));
            user.setAttributes(attributes);


            CredentialRepresentation credential = new CredentialRepresentation();
            credential.setType(CredentialRepresentation.PASSWORD);
            credential.setValue(requestdto.getPassword());
            credential.setTemporary(false);
            user.setCredentials(List.of(credential));

            keycloak.realm("alhome").users().create(user);
            log.info("User created in Keycloak: {}", requestdto.getEmail());


            List<UserRepresentation> users = keycloak.realm("alhome").users().search(requestdto.getEmail());
            if (users.isEmpty()) throw new RuntimeException("User not found after creation!");
            String userId = users.get(0).getId();

            RoleEnum roleEnum;
            try {
                roleEnum = RoleEnum.valueOf(requestdto.getRole().toUpperCase());
            } catch (IllegalArgumentException e) {
                throw new RuntimeException("Invalid role: " + requestdto.getRole());
            }


            assignClientRoleToUser("alhome", "customer-alhome", userId, roleEnum);


            String token = getUserToken(requestdto.getEmail(), requestdto.getPassword());


            UserEntity userEntity = new UserEntity();
            userEntity.setId(UUID.randomUUID().toString());
            userEntity.setName(requestdto.getName());
            userEntity.setEmail(requestdto.getEmail());
            userEntity.setPhoneNumber(requestdto.getPhoneNumber());
            userEntity.setAddress(requestdto.getAddress());
            userEntity.setPassword(requestdto.getPassword());
            userEntity.setStatus("active");

            user_Repo.save(userEntity);
            log.info("User created in local DB: {}", requestdto.getEmail());

            return "User created successfully";

        } catch (Exception e) {
            log.error("Failed to create user in Keycloak: {}", e.getMessage());
            return "Keycloak user creation failed: " + e.getMessage();
        }
    }



    @Override
    public String update(String id, Requestdto requestDto) {
        UserEntity existingUser = user_Repo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found in database"));
        String oldEmail = existingUser.getEmail();

        // Update DB fields
        if (requestDto.getName() != null) existingUser.setName(requestDto.getName());
        if (requestDto.getEmail() != null) existingUser.setEmail(requestDto.getEmail());
        if (requestDto.getAddress() != null) existingUser.setAddress(requestDto.getAddress());
        if (requestDto.getPhoneNumber() != null) existingUser.setPhoneNumber(requestDto.getPhoneNumber());
        if (requestDto.getPassword() != null && !requestDto.getPassword().isBlank()) {
            existingUser.setPassword(requestDto.getPassword());
        }


        user_Repo.save(existingUser);


        if ((requestDto.getEmail() != null && !requestDto.getEmail().equals(oldEmail))
                || (requestDto.getPassword() != null && !requestDto.getPassword().isBlank())
                || (requestDto.getName() != null)) {
            updateUserInKeycloak(oldEmail, requestDto.getEmail(), requestDto.getPassword(), requestDto.getName());
        }


        if (requestDto.getPassword() != null && !requestDto.getPassword().isBlank()) {
            return "User updated successfully. Access token: " +
                    getUserToken(existingUser.getEmail(), requestDto.getPassword());
        }

        return "User updated successfully";
    }
    private void updateUserInKeycloak(String oldEmail, String newEmail, String newPassword, String newName) {
        String[] realms = {"master", "alhome"};

        for (String realmName : realms) {
            try {
                List<UserRepresentation> users = keycloak.realm(realmName).users()
                        .search(oldEmail);

                UserRepresentation user = users.stream()
                        .filter(u -> u.getUsername().equals(oldEmail))
                        .findFirst()
                        .orElse(null);

                if (user != null) {
                    if (newEmail != null && !newEmail.equals(oldEmail)) {
                        user.setUsername(newEmail);
                        user.setEmail(newEmail);
                    }
                    if (newName != null) {
                        user.setFirstName(newName);
                    }

                    keycloak.realm(realmName).users().get(user.getId()).update(user);

                    if (newPassword != null && !newPassword.isBlank()) {
                        CredentialRepresentation credential = new CredentialRepresentation();
                        credential.setTemporary(false);
                        credential.setType(CredentialRepresentation.PASSWORD);
                        credential.setValue(newPassword);

                        keycloak.realm(realmName).users().get(user.getId()).resetPassword(credential);
                    }

                    return;
                }
            } catch (Exception e) {
                log.warn("Could not update in realm {}: {}", realmName, e.getMessage());
            }
        }

        throw new RuntimeException("User not found in any Keycloak realm");
    }
    @Override
    public String delete(String id) {
        if (user_Repo.existsById(id)) {
            user_Repo.deleteById(id);
            return "user deleted successfully";
        } else {
            return "user not found";
        }
    }

    @Override
    public List<ResponseDto> getAll() {
        List<UserEntity> userEntities = user_Repo.findAll();
        return userEntities.stream().map(user -> {
            ResponseDto dto = new ResponseDto();
            dto.setId(user.getId());
            dto.setMessage("success");
            dto.setName(user.getName());
            dto.setEmail(user.getEmail());
            dto.setPhoneNumber(user.getPhoneNumber());
            dto.setAddress(user.getAddress());
            dto.setStatus(user.getStatus());
            dto.setStatuscode(678);
            return dto;
        }).toList();
    }

    @Override
    public ResponseDto login(Map<String, String> credentials) {
        String email = credentials.get("email");
        String password = credentials.get("password");


        UserEntity user = user_Repo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));


        String token = getUserToken(email, password);

        if (token == null || token.isEmpty() || token.equals("local-access-token")) {
            throw new RuntimeException("Invalid credentials or Keycloak token generation failed");
        }


        ResponseDto dto = new ResponseDto();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setPhoneNumber(user.getPhoneNumber());
        dto.setAddress(user.getAddress());
        dto.setStatus(user.getStatus());
        dto.setMessage("Login successful");
        dto.setStatuscode(200);
        dto.setToken(token);

        return dto;
    }


    private String getUserToken(String username, String password) {
        try {
            String tokenUrl = "http://localhost:8084/realms/alhome/protocol/openid-connect/token";

            RestTemplate restTemplate = new RestTemplate();
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);


            MultiValueMap<String, String> body = new LinkedMultiValueMap<>();
            body.add("grant_type", "password");
            body.add("client_id", "customer-alhome");  // your client id
            body.add("client_secret", "nKtJEro1xGK0XuMB8LLrJuXC4Wc5G2t0");  // client secret
            body.add("username", username);
            body.add("password", password);

            HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(body, headers);


            Map<String, Object> response = restTemplate.postForObject(tokenUrl, request, Map.class);

            if (response != null && response.containsKey("access_token")) {
                return (String) response.get("access_token");
            } else {
                log.warn("Keycloak did not return an access token. Response: {}", response);
                return null;
            }

        } catch (Exception e) {
            log.error("Token generation failed: {}", e.getMessage());
            return null;
        }
    }
    private void assignClientRoleToUser(String realmName, String clientId, String userId, RoleEnum roleEnum) {
        try {
            List<ClientRepresentation> clients = keycloak.realm(realmName).clients().findByClientId(clientId);
            if (clients.isEmpty()) {
                throw new RuntimeException("Client not found: " + clientId);
            }

            String clientUUID = clients.get(0).getId();


            String roleName = clientId + "-" + roleEnum.name().toLowerCase();
           

            RoleRepresentation role = keycloak.realm(realmName)
                    .clients()
                    .get(clientUUID)
                    .roles()
                    .get(roleName)
                    .toRepresentation();

            keycloak.realm(realmName)
                    .users()
                    .get(userId)
                    .roles()
                    .clientLevel(clientUUID)
                    .add(List.of(role));

            log.info("Assigned role '{}' to user ID {} in client '{}'", roleName, userId, clientId);

        } catch (Exception e) {
            log.error(" Error assigning role '{}' to user: {}", roleEnum, e.getMessage());
            throw new RuntimeException("Failed to assign role: " + e.getMessage());
        }
    }
}
