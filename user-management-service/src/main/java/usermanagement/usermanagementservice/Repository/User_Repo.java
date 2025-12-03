package usermanagement.usermanagementservice.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import usermanagement.usermanagementservice.Entity.UserEntity;

import java.util.Optional;

@Repository
public interface User_Repo  extends JpaRepository<UserEntity,String> {
    boolean existsByEmailOrPhoneNumber(String email, String phoneNumber);
    boolean existsById(String id);
   Optional<UserEntity> findByEmail(String email);
    Optional<UserEntity> findById(String id);

}
