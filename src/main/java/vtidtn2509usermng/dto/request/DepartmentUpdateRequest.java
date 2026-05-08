package vtidtn2509usermng.dto.request;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DepartmentUpdateRequest {
    @NotEmpty(message = "Name must not be empty")
    private String name;

    @PastOrPresent(message = "Created date must be past or present")
    private Date createDate;
}
