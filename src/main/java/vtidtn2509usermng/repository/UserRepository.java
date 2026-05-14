package vtidtn2509usermng.repository;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import vtidtn2509usermng.entity.Users;

import java.util.List;

public interface UserRepository extends JpaRepository<Users, Integer>, JpaSpecificationExecutor<Users> {
    Users findByUsername(String username);

    @Query("SELECT u FROM Users u, Departments d WHERE u.departmentId = d.id AND "
            + "LOWER(d.name) LIKE LOWER(CONCAT('%', :departmentName, '%'))")
    List<Users> findByDepartmentNameContaining(@Param("departmentName") String departmentName);

//    @Query(value = "select * from users where first_name = :firstName and last_name = :lastName",  nativeQuery = true)
//    List<Users> findByFirstNameAndLastNameQuery(String firstName, String lastName);

    @Query(value = "select u from Users u where u.firstName LIKE :firstName and u.lastName LIKE :lastName")
    List<Users> findByFirstNameAndLastNameHQL(String firstName, String lastName);

    @Transactional
    @Modifying
    @Query(value = "update Users u set u.firstName = :firstName, u.lastName = :lastName where u.id = :id")
    void updateFirstNameAndLastNameHQL(Integer id ,String firstName, String lastName);
}
