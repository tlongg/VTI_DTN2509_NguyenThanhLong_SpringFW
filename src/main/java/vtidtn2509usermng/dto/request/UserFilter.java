package vtidtn2509usermng.dto.request;

import lombok.Data;

@Data
public class UserFilter {
    private String username;
    private String firstName;
    private String lastName;
    private String role;
}
