package vtidtn2509usermng.service;

import vtidtn2509usermng.dto.request.UserCreateRequest;
import vtidtn2509usermng.dto.request.UserFilter;
import vtidtn2509usermng.dto.request.UserUpdateRequest;
import vtidtn2509usermng.entity.Users;

import java.util.List;

public interface IUserService {
    List<Users> getAll();
    Users create(UserCreateRequest user);
    Users update(Integer id,UserUpdateRequest user);
    void delete(Integer id);
    Users getById(Integer id);
    List<Users> searchUsers(String username, String name, String role);
    List<Users> searchUsersV1(UserFilter userFilter);
    List<Users> findUsersByDepartmentName(String departmentName);
}
