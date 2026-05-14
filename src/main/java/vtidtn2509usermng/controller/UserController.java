package vtidtn2509usermng.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vtidtn2509usermng.common.BaseResponse;
import vtidtn2509usermng.dto.request.UserCreateRequest;
import vtidtn2509usermng.dto.request.UserFilter;
import vtidtn2509usermng.dto.request.UserUpdateRequest;
import vtidtn2509usermng.dto.response.UserResponse;
import vtidtn2509usermng.entity.Users;
import vtidtn2509usermng.service.impl.UserServiceImpl;

import java.util.List;

@RestController
@RequestMapping(value = "/v1/users")
public class UserController {
    @Autowired
    private UserServiceImpl userService;

    @GetMapping
    public ResponseEntity<BaseResponse<List<Users>>> getaLL(Pageable pageable) {
        Page<Users> userPage = userService.getAll(pageable);
        return ResponseEntity.ok(BaseResponse.toPage(HttpStatus.OK.value(),"Get All Users successfully!",userPage));
    }

    @GetMapping("/search")
    public BaseResponse<List<UserResponse>> searchUsers(UserFilter  userFilter) {
        return new BaseResponse<>(HttpStatus.OK.value(), userService.searchUsers(userFilter), "Search user successfully!");
    }

    @GetMapping("/search-by-name")
    public BaseResponse<List<Users>> searchUsers(String name) {
        return new BaseResponse<>(HttpStatus.OK.value(), userService.searchUsersByName(name), "Search user successfully!");
    }

    @GetMapping("/by-department")
    public ResponseEntity<BaseResponse<List<Users>>> getUsersByDepartmentName(
            @RequestParam("name") String departmentName) {
        return ResponseEntity.ok(new BaseResponse<>(HttpStatus.OK.value(),
                userService.findUsersByDepartmentName(departmentName),
                "Get users by department name successfully!"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BaseResponse<Users>> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(new BaseResponse<>(HttpStatus.OK.value(), userService.getById(id), "Get User successfully!"));
    }

    @PostMapping
    public ResponseEntity<BaseResponse<Users>> createUser(@RequestBody @Valid UserCreateRequest user) {
        return ResponseEntity.status(HttpStatus.CREATED).body(new BaseResponse<>(HttpStatus.CREATED.value(), userService.create(user),
                "Create User successfully!"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BaseResponse<Users>> updateUserV1(@PathVariable Integer id, @RequestBody UserUpdateRequest userUpdateRequest) {
        userService.update(id, userUpdateRequest);
        return ResponseEntity.status(HttpStatus.OK).body(new BaseResponse<>(HttpStatus.OK.value(), userService.getById(id),
                "Update User successfully!"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponse<Void>> deleteUser(@PathVariable Integer id) {
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
