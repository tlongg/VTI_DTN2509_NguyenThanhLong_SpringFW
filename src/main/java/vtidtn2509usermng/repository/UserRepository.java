package vtidtn2509usermng.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vtidtn2509usermng.entity.Users;

public interface UserRepository extends JpaRepository<Users, Integer> {
    Users findByUsername(String username);
}
