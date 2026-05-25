package vtidtn2509usermng.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vtidtn2509usermng.Specification.UserSpecification;
import vtidtn2509usermng.dto.request.UserCreateRequest;
import vtidtn2509usermng.dto.request.UserFilter;
import vtidtn2509usermng.dto.request.UserUpdateRequest;
import vtidtn2509usermng.dto.response.UserResponse;
import vtidtn2509usermng.entity.Departments;
import vtidtn2509usermng.entity.Users;
import vtidtn2509usermng.execption.ApplicationErrors;
import vtidtn2509usermng.mapper.UserMapper;
import vtidtn2509usermng.repository.DepartmentRepository;
import vtidtn2509usermng.repository.UserRepository;
import vtidtn2509usermng.service.IUserService;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements IUserService {

    private final UserRepository userRepository;
    private final DepartmentRepository departmentRepository;
    private final UserMapper userMapper;

    @Override
    @Transactional(readOnly = true)
    public Page<UserResponse> getAll(Pageable pageable) {
        return userRepository.findAll(pageable).map(userMapper::toUserResponse);
    }

    @Override
    @Transactional
    public UserResponse create(UserCreateRequest user) {
        Users existedUserByUserName = userRepository.findByUsername(user.getUsername());
        if (existedUserByUserName != null) {
            throw ApplicationErrors.USER_USERNAME_EXISTS;
        }

        if (user.getPassword() == null || user.getPassword().length() < 6) {
            throw ApplicationErrors.USER_PASSWORD_NOT_EMPTY;
        }

        if (user.getDepartmentId() != null) {
            Optional<Departments> departmentOptional = departmentRepository.findById(user.getDepartmentId());
            if (departmentOptional.isEmpty()) {
                throw ApplicationErrors.DEPARTMENTS_DEPARTMENT_NOT_FOUND;
            }
        }

        Users newUser = userMapper.toEntity(user);
        return userMapper.toUserResponse(userRepository.save(newUser));
    }

    @Override
    @Transactional
    public void update(Integer id, UserUpdateRequest userUpdateRequest) {
        userRepository.updateFirstNameAndLastNameHQL(id, userUpdateRequest.getFirstName(), userUpdateRequest.getLastName());
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        Optional<Users> user = userRepository.findById(id);
        if (user.isEmpty()) {
            throw ApplicationErrors.USERS_USER_NOT_FOUND;
        }
        userRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponse getById(Integer id) {
        Optional<Users> user = userRepository.findById(id);
        if (user.isEmpty()) {
            throw ApplicationErrors.USERS_USER_NOT_FOUND;
        }
        return userMapper.toUserResponse(user.get());
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserResponse> searchUsers(UserFilter userFilter) {
        String username = userFilter.getUsername();
        String firstName = userFilter.getFirstName();
        String lastName = userFilter.getLastName();
        String role = userFilter.getRole();

        Specification<Users> spec = Specification.where((root, query, cb) -> cb.conjunction());

        if (username != null && !username.isBlank()) {
            spec = spec.and(UserSpecification.findUserNameLike(username));
        }

        if (firstName != null && !firstName.isBlank()) {
            spec = spec.and(UserSpecification.findFirstNameLike(firstName));
        }

        if (lastName != null && !lastName.isBlank()) {
            spec = spec.and(UserSpecification.findLastNameLike(lastName));
        }

        if (role != null && !role.isBlank()) {
            spec = spec.and(UserSpecification.findByRole(role));
        }

        return userMapper.toUserResponseList(userRepository.findAll(spec));
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserResponse> searchUsersByName(String name) {
        return userMapper.toUserResponseList(
                userRepository.findByFirstNameAndLastNameHQL("%" + name + "%", "%" + name + "%"));
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserResponse> findUsersByDepartmentName(String departmentName) {
        if (departmentName == null || departmentName.isBlank()) {
            return Collections.emptyList();
        }
        return userMapper.toUserResponseList(
                userRepository.findByDepartmentNameContaining(departmentName.trim()));
    }
}
