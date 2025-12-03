package usermanagement.usermanagementservice.Controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class DemoController {
    @GetMapping("/api/user/data")
    @PreAuthorize("hasRole('CUSTOMER-ALHOME-USER')")
    public String userData() {
        return "This data is accessible only to USER role";
    }

    // Endpoint accessible only to users with CLIENT role "ADMIN"
    @GetMapping("/api/admin/data")
    @PreAuthorize("hasRole('CUSTOMER-ALHOME-ADMIN')")
    public String adminData() {
        return "This data is accessible only to ADMIN role";
    }

    // Endpoint accessible to either USER or ADMIN roles
    @GetMapping("/api/both/data")
    @PreAuthorize("hasAnyRole('CUSTOMER-ALHOME-USER','CUSTOMER-ALHOME-ADMIN')")
    public String bothRolesData() {
        return "This data is accessible to USER or ADMIN roles";
    }

    // Demo open endpoint for testing without authentication
    @GetMapping("/api/public/info")
    public String publicInfo() {
        return "This endpoint is public and does not require authentication";
    }
}
