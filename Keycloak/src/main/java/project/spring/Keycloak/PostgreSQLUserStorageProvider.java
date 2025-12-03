package project.spring.Keycloak;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.keycloak.component.ComponentModel;
import org.keycloak.credential.CredentialInput;
import org.keycloak.credential.CredentialInputValidator;
import org.keycloak.models.*;
import org.keycloak.models.credential.PasswordCredentialModel;
import org.keycloak.storage.UserStorageProvider;
import org.keycloak.storage.user.UserLookupProvider;

import java.sql.*;
import java.util.logging.Logger;

// ADD CLASS DECLARATION
public class PostgreSQLUserStorageProvider implements UserStorageProvider, UserLookupProvider, CredentialInputValidator {

    private static final Logger logger = Logger.getLogger(PostgreSQLUserStorageProvider.class.getName());
    private final KeycloakSession session;
    private final ComponentModel model;

    public PostgreSQLUserStorageProvider(KeycloakSession session, ComponentModel model) {
        this.session = session;
        this.model = model;
    }

    private Connection getConnection() throws SQLException {
        String url = model.getConfig().getFirst("jdbcUrl");
        String username = model.getConfig().getFirst("username");
        String password = model.getConfig().getFirst("password");

        logger.info("Connecting to PostgreSQL: " + url);
        return DriverManager.getConnection(url, username, password);
    }

    @Override
    public void close() {
        // Connections are closed after each operation
        logger.info("PostgreSQL User Storage Provider closed");
    }

    @Override
    public UserModel getUserById(RealmModel realm, String id) {
        logger.info("Looking up user by ID: " + id);
        String actualUserId = id.contains(":") ? id.split(":")[1] : id;
        return findUserByField("id", actualUserId, realm);
    }

    @Override
    public UserModel getUserByUsername(RealmModel realm, String username) {
        logger.info("Looking up user by username/email: " + username);
        return findUserByField("email", username, realm);
    }

    @Override
    public UserModel getUserByEmail(RealmModel realm, String email) {
        return getUserByUsername(realm, email);
    }

    private UserModel findUserByField(String field, String value, RealmModel realm) {
        String tableName = model.getConfig().getFirst("userTable");
        String sql = "SELECT * FROM " + tableName + " WHERE " + field + " = ? AND status = 'active'";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, value);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                logger.info("User found: " + value);
                return new PostgreSQLUserAdapter(session, realm, model, rs);
            }
            logger.info("User not found: " + value);
            return null;
        } catch (SQLException e) {
            logger.severe("Database error while finding user: " + e.getMessage());
            throw new RuntimeException("Database error: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean supportsCredentialType(String credentialType) {
        return credentialType.equals(PasswordCredentialModel.TYPE);
    }

    @Override
    public boolean isConfiguredFor(RealmModel realm, UserModel user, String credentialType) {
        return supportsCredentialType(credentialType);
    }

    @Override
    public boolean isValid(RealmModel realm, UserModel user, CredentialInput input) {
        // FIXED: Changed Java 17 pattern matching to traditional instanceof
        if (!(input instanceof UserCredentialModel)) return false;

        UserCredentialModel cred = (UserCredentialModel) input;
        String inputPassword = cred.getChallengeResponse();

        String tableName = model.getConfig().getFirst("userTable");
        String sql = "SELECT password FROM " + tableName + " WHERE email = ?";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, user.getUsername());
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String dbPassword = rs.getString("password");
                boolean isValid = inputPassword.equals(dbPassword);
                logger.info("Password validation for " + user.getUsername() + ": " + (isValid ? "VALID" : "INVALID"));
                return isValid;
            }
            logger.info("User not found for password validation: " + user.getUsername());
            return false;
        } catch (SQLException e) {
            logger.severe("Database error during password validation: " + e.getMessage());
            throw new RuntimeException("Database error: " + e.getMessage(), e);
        }
    }
}
