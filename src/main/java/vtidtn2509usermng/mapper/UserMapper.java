package vtidtn2509usermng.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import vtidtn2509usermng.dto.request.UserCreateRequest;
import vtidtn2509usermng.dto.response.UserResponse;
import vtidtn2509usermng.entity.Users;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "departmentName", source = "department.name")
    @Mapping(target = "departmentId", source = "department.id")
    UserResponse toUserResponse(Users user);

    List<UserResponse> toUserResponseList(List<Users> users);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "department", ignore = true)
    Users toEntity(UserCreateRequest userCreateRequest);
}
