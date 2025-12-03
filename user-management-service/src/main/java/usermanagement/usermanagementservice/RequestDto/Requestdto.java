package usermanagement.usermanagementservice.RequestDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class Requestdto {
    private String name;
    private String email;
    private String password;
    private String address;
    private String phoneNumber;
    private String role;
    private String realm;
    private String client;
}
