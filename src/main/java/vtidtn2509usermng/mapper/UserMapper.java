package vtidtn2509usermng.mapper;

import org.mapstruct.Mapper;
import vtidtn2509usermng.dto.request.UserCreateRequest;
import vtidtn2509usermng.dto.response.UserResponse;
import vtidtn2509usermng.entity.Users;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserResponse toUserResponse(Users user);
    List<UserResponse> toUserResponseList(List<Users> users);
    Users fromUserResponse(UserCreateRequest UserCreateRequest);
}
