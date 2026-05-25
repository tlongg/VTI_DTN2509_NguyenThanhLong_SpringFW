package vtidtn2509usermng.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import vtidtn2509usermng.entity.Users;

import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DepartmentResponse {
    private Integer id;
    private String name;
    private Date createdDate;
    private List<Users> users;
    // add comment for branch feature login
}
