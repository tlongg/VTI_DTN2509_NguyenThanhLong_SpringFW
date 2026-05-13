package vtidtn2509usermng.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vtidtn2509usermng.common.BaseResponse;
import vtidtn2509usermng.dto.request.UserCreateRequest;
import vtidtn2509usermng.dto.request.UserFilter;
import vtidtn2509usermng.dto.request.UserUpdateRequest;
import vtidtn2509usermng.entity.Users;
import vtidtn2509usermng.service.impl.UserServiceImpl;

import java.util.List;

@RestController
@RequestMapping(value = "/v1/users")
public class UserController {
    @Autowired
    private UserServiceImpl userService;

    @GetMapping
    public ResponseEntity<BaseResponse<List<Users>>> getaLL() {
        return ResponseEntity.ok(new BaseResponse<>(HttpStatus.OK.value(), userService.getAll(), "Get All Users successfully!"));
    }

    @GetMapping("/search")
    public ResponseEntity<BaseResponse<List<Users>>> searchUsers(
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String role) {
        return ResponseEntity.ok(
                new BaseResponse<>(HttpStatus.OK.value(), userService.searchUsers(username, name, role), "Search users successfully!"));
    }

    @GetMapping("/search-v1")
    public BaseResponse<List<Users>> searchUsers(UserFilter  userFilter) {
        return new BaseResponse<>(HttpStatus.OK.value(), userService.searchUsersV1(userFilter), "Search user successfully!");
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
    public ResponseEntity<BaseResponse<Users>> updateUser(@PathVariable Integer id, @RequestBody UserUpdateRequest userUpdateRequest) {
        return ResponseEntity.status(HttpStatus.OK).body(new BaseResponse<>(HttpStatus.OK.value(), userService.update(id, userUpdateRequest),
                "Update User successfully!"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponse<Void>> deleteUser(@PathVariable Integer id) {
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
