package vtidtn2509usermng.Specification;

import org.springframework.data.jpa.domain.Specification;
import vtidtn2509usermng.entity.Users;

public class UserSpecification {
    public static Specification<Users> findUserNameLike(String userName) {
        String pattern = "%" + userName + "%";
        return (root, query, builder) -> builder.like(root.get("username"), pattern);
    }

    public static Specification<Users> findFirstNameLike(String firstName) {
        String pattern = "%" + firstName + "%";
        return (root, query, builder) -> builder.like(root.get("firstName"), pattern);
    }

    public static Specification<Users> findLastNameLike(String lastName) {
        String pattern = "%" + lastName + "%";
        return (root, query, builder) -> builder.like(root.get("lastName"), pattern);
    }

    public static Specification<Users> findByRole(String role) {
        String pattern = "%" + role + "%";
        return (root, query, builder) -> builder.equal(root.get("role"), pattern);
    }
}
