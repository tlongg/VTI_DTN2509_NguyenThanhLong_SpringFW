package vtidtn2509usermng.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import vtidtn2509usermng.common.BaseResponse;
import vtidtn2509usermng.dto.request.DepartmentCreateRequest;
import vtidtn2509usermng.dto.request.DepartmentUpdateRequest;
import vtidtn2509usermng.dto.response.DepartmentResponse;
import vtidtn2509usermng.service.IDepartmentService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping(value = "/v1/departments")
@RequiredArgsConstructor
public class DepartmentController {
    private final IDepartmentService departmentService;

    @GetMapping
    public BaseResponse<List<DepartmentResponse>> getAll(Pageable pageable) {
        Page<DepartmentResponse> departmentPage = departmentService.getAll(pageable);
        return BaseResponse.toPage(HttpStatus.OK.value(), "Get All Departments successfully!", departmentPage);
    }

    @GetMapping("/search")
    public BaseResponse<List<DepartmentResponse>> searchDepartments(
            @RequestParam(required = false) String name,
            @RequestParam(value = "created_from", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate createdFrom,
            @RequestParam(value = "created_to", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate createdTo) {
        return new BaseResponse<>(HttpStatus.OK.value(), departmentService.search(name, createdFrom, createdTo),
                "Search departments successfully!");
    }

    @GetMapping("/{id}")
    public BaseResponse<DepartmentResponse> getById(@PathVariable Integer id) {
        return new BaseResponse<>(HttpStatus.OK.value(), departmentService.getById(id), "Get Department successfully!");
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BaseResponse<DepartmentResponse> createDepartment(@RequestBody @Valid DepartmentCreateRequest department) {
        return new BaseResponse<>(HttpStatus.CREATED.value(), departmentService.create(department), "Create Department successfully!");
    }

    @PutMapping("/{id}")
    public BaseResponse<DepartmentResponse> updateDepartment(@PathVariable Integer id, @RequestBody DepartmentUpdateRequest departmentUpdateRequest) {
        departmentService.update(id, departmentUpdateRequest);
        return new BaseResponse<>(HttpStatus.OK.value(), departmentService.getById(id), "Update Department successfully!");
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteDepartment(@PathVariable Integer id) {
        departmentService.delete(id);
    }
}
