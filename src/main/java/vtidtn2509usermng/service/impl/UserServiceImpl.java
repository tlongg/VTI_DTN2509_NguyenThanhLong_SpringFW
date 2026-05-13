package vtidtn2509usermng.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import vtidtn2509usermng.Specification.UserSpecification;
import vtidtn2509usermng.dto.request.UserCreateRequest;
import vtidtn2509usermng.dto.request.UserFilter;
import vtidtn2509usermng.dto.request.UserUpdateRequest;
import vtidtn2509usermng.entity.Departments;
import vtidtn2509usermng.entity.Users;
import vtidtn2509usermng.execption.ApplicationErrors;
import vtidtn2509usermng.repository.DepartmentRepository;
import vtidtn2509usermng.repository.UserRepository;
import vtidtn2509usermng.service.IUserService;

import java.util.Collections;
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
            throw ApplicationErrors.USER_USERNAME_EXISTS;
        }

        if (user.getDepartmentId() != null) {
            Optional<Departments> departmentOptional = departmentRepository.findById(user.getDepartmentId());
            if (departmentOptional.isEmpty()) {
                throw ApplicationErrors.DEPARTMENTS_DEPARTMENT_NOT_FOUND;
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
            Optional<Departments> departmentOptional = departmentRepository.findById(userUpdateRequest.getDepartmentId());
            if (departmentOptional.isEmpty()) {
                throw ApplicationErrors.USERS_USER_NOT_FOUND;
            }
        }

        Optional<Users> existedUser = userRepository.findById(id);
        if(existedUser.isEmpty()){
            throw ApplicationErrors.USERS_USER_NOT_FOUND;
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
            throw ApplicationErrors.USERS_USER_NOT_FOUND;
        }
        userRepository.deleteById(id);
    }

    @Override
    public Users getById(Integer id) {
        Optional<Users> user = userRepository.findById(id);
        if(user.isEmpty()){
            throw ApplicationErrors.USERS_USER_NOT_FOUND;
        }
        return user.get();
    }

    @Override
    public List<Users> searchUsers(String username, String name, String role) {
        String u = (username != null && !username.isBlank()) ? username.trim() : null;
        String n = (name != null && !name.isBlank()) ? name.trim() : null;
        String r = (role != null && !role.isBlank()) ? role.trim() : null;
        return userRepository.searchUsers(u, n, r);
    }

    @Override
    public List<Users> searchUsersV1(UserFilter userFilter) {
        String username  = userFilter.getUsername();
        String firstName  = userFilter.getFirstName();
        String lastName = userFilter.getLastName();
        String role = userFilter.getRole();

        Specification<Users> spec = Specification.where((root, query, cb) -> cb.conjunction());

        if(username != null && !username.isBlank()){
            spec = spec.and(UserSpecification.findUserNameLike(username));
        }

        if(firstName != null && !firstName.isBlank()){
            spec = spec.and(UserSpecification.findFirstNameLike(firstName));
        }

        if(lastName != null && !lastName.isBlank()){
            spec = spec.and(UserSpecification.findLastNameLike(lastName));
        }

        if(role != null && !role.isBlank()){
            spec = spec.and(UserSpecification.findByRole(role));
        }

        return userRepository.findAll(spec);
    }

    @Override
    public List<Users> findUsersByDepartmentName(String departmentName) {
        if (departmentName == null || departmentName.isBlank()) {
            return Collections.emptyList();
        }
        return userRepository.findByDepartmentNameContaining(departmentName.trim());
    }
}
