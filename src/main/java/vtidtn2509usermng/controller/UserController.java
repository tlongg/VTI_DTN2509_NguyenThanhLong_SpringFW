package vtidtn2509usermng.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import vtidtn2509usermng.common.BaseResponse;
import vtidtn2509usermng.dto.request.UserCreateRequest;
import vtidtn2509usermng.dto.request.UserFilter;
import vtidtn2509usermng.dto.request.UserUpdateRequest;
import vtidtn2509usermng.dto.response.UserResponse;
import vtidtn2509usermng.service.IUserService;

import java.util.List;

@RestController
@RequestMapping(value = "/v1/users")
@RequiredArgsConstructor
public class UserController {
    private final IUserService userService;

    @GetMapping
    public BaseResponse<List<UserResponse>> getAll(Pageable pageable) {
        Page<UserResponse> userPage = userService.getAll(pageable);
        return BaseResponse.toPage(HttpStatus.OK.value(), "Get All Users successfully!", userPage);
    }

    @GetMapping("/search")
    public BaseResponse<List<UserResponse>> searchUsers(UserFilter userFilter) {
        return new BaseResponse<>(HttpStatus.OK.value(), userService.searchUsers(userFilter), "Search user successfully!");
    }

    @GetMapping("/search-by-name")
    public BaseResponse<List<UserResponse>> searchUsers(String name) {
        return new BaseResponse<>(HttpStatus.OK.value(), userService.searchUsersByName(name), "Search user successfully!");
    }

    @GetMapping("/by-department")
    public BaseResponse<List<UserResponse>> getUsersByDepartmentName(
            @RequestParam("name") String departmentName) {
        return new BaseResponse<>(HttpStatus.OK.value(),
                userService.findUsersByDepartmentName(departmentName),
                "Get users by department name successfully!");
    }

    @GetMapping("/{id}")
    public BaseResponse<UserResponse> getById(@PathVariable Integer id) {
        return new BaseResponse<>(HttpStatus.OK.value(), userService.getById(id), "Get User successfully!");
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BaseResponse<UserResponse> createUser(@RequestBody @Valid UserCreateRequest user) {
        return new BaseResponse<>(HttpStatus.CREATED.value(), userService.create(user), "Create User successfully!");
    }

    @PutMapping("/{id}")
    public BaseResponse<UserResponse> updateUserV1(@PathVariable Integer id, @RequestBody UserUpdateRequest userUpdateRequest) {
        userService.update(id, userUpdateRequest);
        return new BaseResponse<>(HttpStatus.OK.value(), userService.getById(id), "Update User successfully!");
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteUser(@PathVariable Integer id) {
        userService.delete(id);
    }
}
