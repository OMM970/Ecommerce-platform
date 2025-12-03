package usermanagement.usermanagementservice.Controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import usermanagement.usermanagementservice.RequestDto.Requestdto;
import usermanagement.usermanagementservice.ResponseDto.ResponseDto;
import usermanagement.usermanagementservice.Service.User_service;

import java.util.Map;

@RestController
@RequestMapping("api/v1/user")
@RequiredArgsConstructor
public class User_Controller {
    private final User_service userservice;

    @PostMapping("/login")
    public ResponseEntity<ResponseDto> login(@RequestBody Map<String, String> credentials) {
        ResponseDto user = userservice.login(credentials);
        return ResponseEntity.ok(user);
    }

    @PostMapping("/register")
    public String create(@RequestBody Requestdto requestdto) {
        return userservice.create(requestdto);
    }


    @PreAuthorize("hasAnyRole('CUSTOMER-ALHOME-USER','CUSTOMER-ALHOME-ADMIN')")
    @PutMapping("/update/{id}")
    public String update(@PathVariable String id ,@RequestBody Requestdto requestdto) {
        return userservice.update(id,requestdto);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable String id) {
        return userservice.delete(id);
    }

    @GetMapping("/all")
    public Iterable<usermanagement.usermanagementservice.ResponseDto.ResponseDto> getAll() {
        return userservice.getAll();
    }

    @GetMapping("/{id}")
    public usermanagement.usermanagementservice.ResponseDto.ResponseDto getById(@PathVariable String id) {
        return userservice.getAll().stream().filter(user -> user.getId().equals(id)).findFirst().orElse(null);
    }

}
