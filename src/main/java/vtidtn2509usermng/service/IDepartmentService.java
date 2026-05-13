package vtidtn2509usermng.service;

import vtidtn2509usermng.dto.request.DepartmentCreateRequest;
import vtidtn2509usermng.dto.request.DepartmentUpdateRequest;
import vtidtn2509usermng.entity.Departments;

import java.time.LocalDate;
import java.util.List;

public interface IDepartmentService {
    List<Departments> getAll();

    List<Departments> search(String name, LocalDate createdFrom, LocalDate createdTo);
    Departments getById(Integer id);
    Departments create(DepartmentCreateRequest departmentCreateRequest);
    Departments update(Integer id, DepartmentUpdateRequest departmentUpdateRequest);
    void delete(Integer id);
}
