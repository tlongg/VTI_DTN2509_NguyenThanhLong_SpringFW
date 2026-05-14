package vtidtn2509usermng.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import vtidtn2509usermng.dto.request.UserCreateRequest;
import vtidtn2509usermng.dto.request.UserFilter;
import vtidtn2509usermng.dto.request.UserUpdateRequest;
import vtidtn2509usermng.dto.response.UserResponse;
import vtidtn2509usermng.entity.Users;

import java.util.List;

public interface IUserService {
    Page<Users> getAll(Pageable pageable);
    Users create(UserCreateRequest user);
    void update(Integer id, UserUpdateRequest user);
    void delete(Integer id);
    Users getById(Integer id);
    List<UserResponse> searchUsers(UserFilter userFilter);
    List<Users> searchUsersByName(String name);
    List<Users> findUsersByDepartmentName(String departmentName);
}
