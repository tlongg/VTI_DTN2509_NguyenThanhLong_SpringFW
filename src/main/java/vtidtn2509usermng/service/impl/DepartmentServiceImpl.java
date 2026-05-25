package vtidtn2509usermng.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vtidtn2509usermng.dto.request.DepartmentCreateRequest;
import vtidtn2509usermng.dto.request.DepartmentUpdateRequest;
import vtidtn2509usermng.dto.response.DepartmentResponse;
import vtidtn2509usermng.entity.Departments;
import vtidtn2509usermng.execption.ApplicationErrors;
import vtidtn2509usermng.mapper.DepartmentMapper;
import vtidtn2509usermng.repository.DepartmentRepository;
import vtidtn2509usermng.service.IDepartmentService;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements IDepartmentService {

    private final DepartmentRepository departmentRepository;
    private final DepartmentMapper departmentMapper;

    @Override
    @Transactional(readOnly = true)
    public Page<DepartmentResponse> getAll(Pageable pageable) {
        return departmentRepository.findAll(pageable)
                .map(departmentMapper::toDepartmentResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DepartmentResponse> search(String name, LocalDate createdFrom, LocalDate createdTo) {
        if (createdFrom != null && createdTo != null && createdFrom.isAfter(createdTo)) {
            throw ApplicationErrors.DEPARTMENTS_INVALID_DATE_RANGE;
        }
        String nameFilter = (name == null || name.isBlank()) ? null : name.trim();
        ZoneId zone = ZoneId.systemDefault();
        Date from = createdFrom == null ? null : Date.from(createdFrom.atStartOfDay(zone).toInstant());
        Date toExclusive = createdTo == null ? null : Date.from(createdTo.plusDays(1).atStartOfDay(zone).toInstant());
        return departmentMapper.toDepartmentResponseList(departmentRepository.search(nameFilter, from, toExclusive));
    }

    @Override
    @Transactional(readOnly = true)
    public DepartmentResponse getById(Integer id) {
        Optional<Departments> department = departmentRepository.findById(id);
        if (department.isEmpty()) {
            throw ApplicationErrors.DEPARTMENTS_DEPARTMENT_NOT_FOUND;
        }
        return departmentMapper.toDepartmentResponse(department.get());
    }

    @Override
    @Transactional
    public DepartmentResponse create(DepartmentCreateRequest departmentCreateRequest) {
        Departments department = departmentMapper.toEntity(departmentCreateRequest);
        department.setCreatedDate(new Date());
        return departmentMapper.toDepartmentResponse(departmentRepository.save(department));
    }

    @Override
    @Transactional
    public void update(Integer id, DepartmentUpdateRequest departmentUpdateRequest) {
        Optional<Departments> existedDepartment = departmentRepository.findById(id);
        if (existedDepartment.isEmpty()) {
            throw ApplicationErrors.DEPARTMENTS_DEPARTMENT_NOT_FOUND;
        }

        Departments department = existedDepartment.get();
        department.setName(departmentUpdateRequest.getName());
        department.setCreatedDate(departmentUpdateRequest.getCreateDate());
        departmentRepository.save(department);
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        Optional<Departments> department = departmentRepository.findById(id);
        if (department.isEmpty()) {
            throw ApplicationErrors.DEPARTMENTS_DEPARTMENT_NOT_FOUND;
        }
        departmentRepository.deleteById(id);
    }
}
