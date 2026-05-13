package vtidtn2509usermng.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vtidtn2509usermng.common.BaseResponse;
import vtidtn2509usermng.dto.request.DepartmentCreateRequest;
import vtidtn2509usermng.dto.request.DepartmentUpdateRequest;
import vtidtn2509usermng.entity.Departments;
import vtidtn2509usermng.service.impl.DepartmentServiceImpl;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping(value = "/v1/departments")
public class DepartmentController {
    @Autowired
    private DepartmentServiceImpl departmentService;

    @GetMapping
    public ResponseEntity<BaseResponse<List<Departments>>> getDepartment() {
        return ResponseEntity.ok(new BaseResponse<>(HttpStatus.OK.value(), departmentService.getAll(), "Get All Departments successfully!"));
    }

    @GetMapping("/search")
    public ResponseEntity<BaseResponse<List<Departments>>> searchDepartments(
            @RequestParam(required = false) String name,
            @RequestParam(value = "created_from", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate createdFrom,
            @RequestParam(value = "created_to", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate createdTo) {
        List<Departments> data = departmentService.search(name, createdFrom, createdTo);
        return ResponseEntity.ok(new BaseResponse<>(HttpStatus.OK.value(), data, "Search departments successfully!"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BaseResponse<Departments>> getDepartmentById(@PathVariable Integer id) {
        return ResponseEntity.ok(new BaseResponse<>(HttpStatus.OK.value(), departmentService.getById(id), "Get Department successfully!"));
    }

    @PostMapping
    public ResponseEntity<BaseResponse<Departments>> addDepartment(@RequestBody DepartmentCreateRequest department) {
        return ResponseEntity.status(HttpStatus.CREATED).body(new BaseResponse<>(HttpStatus.CREATED.value(), departmentService.create(department), "Create Department successfully!"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BaseResponse<Departments>> updateDepartment(@PathVariable Integer id, @RequestBody DepartmentUpdateRequest departmentUpdateRequest) {
        return ResponseEntity.status(HttpStatus.OK).body(new BaseResponse<>(HttpStatus.OK.value(), departmentService.update(id, departmentUpdateRequest),
                "Update Department successfully!"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponse<Void>> deleteDepartment(@PathVariable Integer id) {
        departmentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
