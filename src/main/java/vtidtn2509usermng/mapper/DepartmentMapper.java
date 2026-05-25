package vtidtn2509usermng.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import vtidtn2509usermng.dto.request.DepartmentCreateRequest;
import vtidtn2509usermng.dto.response.DepartmentResponse;
import vtidtn2509usermng.entity.Departments;
import vtidtn2509usermng.entity.Users;

import java.util.List;

@Mapper(componentModel = "spring")
public interface DepartmentMapper {

    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "userName", source = "user.username")
    DepartmentResponse toDepartmentResponse(Departments department);

    List<DepartmentResponse> toDepartmentResponseList(List<Departments> departments);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdDate", ignore = true)
    @Mapping(target = "users", ignore = true)
    Departments toEntity(DepartmentCreateRequest departmentCreateRequest);
}
