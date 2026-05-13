package vtidtn2509usermng.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vtidtn2509usermng.dto.request.DepartmentCreateRequest;
import vtidtn2509usermng.dto.request.DepartmentUpdateRequest;
import vtidtn2509usermng.entity.Departments;
import vtidtn2509usermng.execption.ApplicationErrors;
import vtidtn2509usermng.repository.DepartmentRepository;
import vtidtn2509usermng.service.IDepartmentService;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class DepartmentServiceImpl implements IDepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Override
    public List<Departments> getAll() {
        return departmentRepository.findAll();
    }

    @Override
    public List<Departments> search(String name, LocalDate createdFrom, LocalDate createdTo) {
        if (createdFrom != null && createdTo != null && createdFrom.isAfter(createdTo)) {
            throw ApplicationErrors.DEPARTMENTS_INVALID_DATE_RANGE;
        }
        String nameFilter = (name == null || name.isBlank()) ? null : name.trim();
        ZoneId zone = ZoneId.systemDefault();
        Date from = createdFrom == null ? null : Date.from(createdFrom.atStartOfDay(zone).toInstant());
        Date toExclusive = createdTo == null ? null : Date.from(createdTo.plusDays(1).atStartOfDay(zone).toInstant());
        return departmentRepository.search(nameFilter, from, toExclusive);
    }

    @Override
    public Departments getById(Integer id) {
        Optional<Departments> department = departmentRepository.findById(id);
        if(department.isEmpty()){
            throw ApplicationErrors.DEPARTMENTS_DEPARTMENT_NOT_FOUND;
        }
        return department.get();
    }

    @Override
    public Departments create(DepartmentCreateRequest departmentCreateRequest) {
        Departments department = new Departments();
        department.setName(departmentCreateRequest.getName());
        department.setCreatedDate(new Date());
        return departmentRepository.save(department);
    }

    @Override
    public Departments update(Integer id, DepartmentUpdateRequest departmentUpdateRequest) {
        Optional<Departments> existedDepartment = departmentRepository.findById(id);
        if(existedDepartment.isEmpty()){
            throw ApplicationErrors.DEPARTMENTS_DEPARTMENT_NOT_FOUND;
        }

        Departments department = existedDepartment.get();
        department.setName(departmentUpdateRequest.getName());
        department.setCreatedDate(departmentUpdateRequest.getCreateDate());
        return departmentRepository.save(department);
    }

    @Override
    public void delete(Integer id) {
        Optional<Departments> department = departmentRepository.findById(id);
        if(department.isEmpty()){
            throw ApplicationErrors.DEPARTMENTS_DEPARTMENT_NOT_FOUND;
        }
        departmentRepository.deleteById(id);
    }
}
