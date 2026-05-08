package vtidtn2509usermng.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vtidtn2509usermng.dto.request.DepartmentCreateRequest;
import vtidtn2509usermng.dto.request.DepartmentUpdateRequest;
import vtidtn2509usermng.entity.Department;
import vtidtn2509usermng.repository.DepartmentRepository;
import vtidtn2509usermng.service.IDepartmentService;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class DepartmentServiceImpl implements IDepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Override
    public List<Department> getAll() {
        return departmentRepository.findAll();
    }

    @Override
    public Department getById(Integer id) {
        Optional<Department> department = departmentRepository.findById(id);
        if(department.isEmpty()){
            throw new RuntimeException("Department not found");
        }
        return department.get();
    }

    @Override
    public Department create(DepartmentCreateRequest departmentCreateRequest) {
        Department department = new Department();
        department.setName(departmentCreateRequest.getName());
        department.setCreatedDate(new Date());
        return departmentRepository.save(department);
    }

    @Override
    public Department update(Integer id, DepartmentUpdateRequest departmentUpdateRequest) {
        Optional<Department> existedDepartment = departmentRepository.findById(id);
        if(existedDepartment.isEmpty()){
            throw new RuntimeException("Department not found");
        }

        Department department = existedDepartment.get();
        department.setName(departmentUpdateRequest.getName());
        department.setCreatedDate(departmentUpdateRequest.getCreateDate());
        return departmentRepository.save(department);
    }

    @Override
    public void delete(Integer id) {
        Optional<Department> department = departmentRepository.findById(id);
        if(department.isEmpty()){
            throw new RuntimeException("Department not found");
        }
        departmentRepository.deleteById(id);
    }
}
