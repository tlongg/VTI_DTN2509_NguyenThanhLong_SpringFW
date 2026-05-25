package vtidtn2509usermng.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import vtidtn2509usermng.dto.request.DepartmentCreateRequest;
import vtidtn2509usermng.dto.request.DepartmentUpdateRequest;
import vtidtn2509usermng.dto.response.DepartmentResponse;

import java.time.LocalDate;
import java.util.List;

public interface IDepartmentService {
    Page<DepartmentResponse> getAll(Pageable pageable);

    List<DepartmentResponse> search(String name, LocalDate createdFrom, LocalDate createdTo);

    DepartmentResponse getById(Integer id);

    DepartmentResponse create(DepartmentCreateRequest departmentCreateRequest);

    void update(Integer id, DepartmentUpdateRequest departmentUpdateRequest);

    void delete(Integer id);
}
