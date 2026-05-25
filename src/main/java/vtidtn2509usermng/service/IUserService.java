package vtidtn2509usermng.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import vtidtn2509usermng.dto.request.UserCreateRequest;
import vtidtn2509usermng.dto.request.UserFilter;
import vtidtn2509usermng.dto.request.UserUpdateRequest;
import vtidtn2509usermng.dto.response.UserResponse;

import java.util.List;

public interface IUserService {
    Page<UserResponse> getAll(Pageable pageable);

    UserResponse create(UserCreateRequest user);

    void update(Integer id, UserUpdateRequest user);

    void delete(Integer id);

    UserResponse getById(Integer id);

    List<UserResponse> searchUsers(UserFilter userFilter);

    List<UserResponse> searchUsersByName(String name);

    List<UserResponse> findUsersByDepartmentName(String departmentName);
}
