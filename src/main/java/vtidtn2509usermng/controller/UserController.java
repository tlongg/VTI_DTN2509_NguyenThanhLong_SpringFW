package vtidtn2509usermng.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vtidtn2509usermng.dto.request.UserCreateRequest;
import vtidtn2509usermng.dto.request.UserUpdateRequest;
import vtidtn2509usermng.entity.Users;
import vtidtn2509usermng.service.impl.UserServiceImpl;

import java.util.List;

@RestController
@RequestMapping(value = "/v1/users")
public class UserController {
    @Autowired
    private UserServiceImpl userService;

    // REST FULL: 1 NGUYEN TAC THIET KE API
    // tao du lieu: post
    // cap nhat du lieu: PUT
    // xoa du lieu: delete
    // lay du lieu: get
    @GetMapping
    public List<Users> getaLL() {
        return userService.getAll();
    }

    @PostMapping
    public ResponseEntity<Users> createUser(@RequestBody @Valid UserCreateRequest user) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.create(user));
    }

    @PutMapping( "/{id}")
    public ResponseEntity<Users> updateUser(@PathVariable Integer id, @RequestBody UserUpdateRequest userUpdateRequest) {
        return ResponseEntity.status(HttpStatus.OK).body(userService.update(id, userUpdateRequest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Integer id) {
        userService.delete(id);
        ResponseEntity.status(HttpStatus.NO_CONTENT);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public Users getById(@PathVariable Integer id) {
        return userService.getById(id);
    }

}
