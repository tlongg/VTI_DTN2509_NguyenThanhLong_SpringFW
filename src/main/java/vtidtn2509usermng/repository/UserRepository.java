package vtidtn2509usermng.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import vtidtn2509usermng.entity.Users;

import java.util.List;

public interface UserRepository extends JpaRepository<Users, Integer>, JpaSpecificationExecutor<Users> {
    Users findByUsername(String username);

    @Query("SELECT u FROM Users u WHERE "
            + "(:username IS NULL OR LOWER(u.username) LIKE LOWER(CONCAT('%', :username, '%'))) AND "
            + "(:name IS NULL OR LOWER(u.firstName) LIKE LOWER(CONCAT('%', :name, '%')) "
            + "OR LOWER(u.lastName) LIKE LOWER(CONCAT('%', :name, '%'))) AND "
            + "(:role IS NULL OR LOWER(u.role) LIKE LOWER(CONCAT('%', :role, '%')))")
    List<Users> searchUsers(
            @Param("username") String username,
            @Param("name") String name,
            @Param("role") String role);

    @Query("SELECT u FROM Users u, Departments d WHERE u.departmentId = d.id AND "
            + "LOWER(d.name) LIKE LOWER(CONCAT('%', :departmentName, '%'))")
    List<Users> findByDepartmentNameContaining(@Param("departmentName") String departmentName);
}
