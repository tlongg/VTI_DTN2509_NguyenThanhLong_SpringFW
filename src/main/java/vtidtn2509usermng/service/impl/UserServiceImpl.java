package vtidtn2509usermng.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import vtidtn2509usermng.dto.request.UserCreateRequest;
import vtidtn2509usermng.dto.request.UserUpdateRequest;
import vtidtn2509usermng.entity.Department;
import vtidtn2509usermng.entity.Users;
import vtidtn2509usermng.repository.DepartmentRepository;
import vtidtn2509usermng.repository.UserRepository;
import vtidtn2509usermng.service.IUserService;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements IUserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Override
    public List<Users> getAll() {
        return userRepository.findAll();
    }

    @Override
    public Users create(UserCreateRequest user) {
        Users existedUserByUserName = userRepository.findByUsername(user.getUsername());
        if(existedUserByUserName != null){
            throw new RuntimeException("Username already exists");
        }

        if (user.getDepartmentId() != null) {
            Optional<Department> departmentOptional = departmentRepository.findById(user.getDepartmentId());
            if (departmentOptional.isEmpty()) {
                throw new RuntimeException("Department not found");
            }
        }

        Users newUser = new Users();
        newUser.setUsername(user.getUsername());
        newUser.setPassword(user.getPassword());
        newUser.setDepartmentId(user.getDepartmentId());
        newUser.setFirstName(user.getFirstName());
        newUser.setLastName(user.getLastName());
        newUser.setRole(user.getRole());

        return userRepository.save(newUser);
    }

    @Override
    public Users update(Integer id, UserUpdateRequest userUpdateRequest) {
        if (userUpdateRequest.getDepartmentId() != null) {
            Optional<Department> departmentOptional = departmentRepository.findById(userUpdateRequest.getDepartmentId());
            if (departmentOptional.isEmpty()) {
                throw new RuntimeException("Department not found");
            }
        }

        Optional<Users> existedUser = userRepository.findById(id);
        if(existedUser.isEmpty()){
            throw new RuntimeException("User not found");
        }

        Users user = existedUser.get();
        user.setFirstName(userUpdateRequest.getFirstName());
        user.setLastName(userUpdateRequest.getLastName());
        user.setRole(userUpdateRequest.getRole());
        user.setDepartmentId(userUpdateRequest.getDepartmentId());
        return userRepository.save(user);
    }

    @Override
    public void delete(Integer id) {
        Optional<Users> user = userRepository.findById(id);
        if(user.isEmpty()){
            throw new RuntimeException("User not found");
        }
        userRepository.deleteById(id);
    }

    @Override
    public Users getById(Integer id) {
        Optional<Users> user = userRepository.findById(id);
        if(user.isEmpty()){
            throw new RuntimeException("User not found");
        }
        return user.get();
    }
}
