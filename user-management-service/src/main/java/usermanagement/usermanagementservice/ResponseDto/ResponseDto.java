package usermanagement.usermanagementservice.ResponseDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ResponseDto {
    private String id;
    private String name;
    private String email;
    private String status;
    private String address;
    private String phoneNumber;
    private String message;
    private int statuscode;
    private String token;
}
