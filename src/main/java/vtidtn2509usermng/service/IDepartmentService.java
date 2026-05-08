package vtidtn2509usermng.service;

import vtidtn2509usermng.dto.request.DepartmentCreateRequest;
import vtidtn2509usermng.dto.request.DepartmentUpdateRequest;
import vtidtn2509usermng.dto.request.UserCreateRequest;
import vtidtn2509usermng.dto.request.UserUpdateRequest;
import vtidtn2509usermng.entity.Department;
import vtidtn2509usermng.entity.Users;

import java.util.List;

public interface IDepartmentService {
    List<Department> getAll();
    Department getById(Integer id);
    Department create(DepartmentCreateRequest departmentCreateRequest);
    Department update(Integer id, DepartmentUpdateRequest departmentUpdateRequest);
    void delete(Integer id);
}
