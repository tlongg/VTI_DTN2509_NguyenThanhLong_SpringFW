package vtidtn2509usermng.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vtidtn2509usermng.dto.request.DepartmentCreateRequest;
import vtidtn2509usermng.entity.Department;
import vtidtn2509usermng.service.impl.DepartmentServiceImpl;

import java.util.List;

@RestController
@RequestMapping(value = "/v1/departments")
public class DepartmentController {
    @Autowired
    private DepartmentServiceImpl departmentService;

    @GetMapping
    public List<Department> getDepartment() {
        return departmentService.getAll();
    }

    @GetMapping("/{id}")
    public Department getDepartmentById(@PathVariable Integer id) {
        return departmentService.getById(id);
    }

    @PostMapping("/departments")
    public ResponseEntity<Department> addDepartment(@RequestBody DepartmentCreateRequest department) {
        return ResponseEntity.status(HttpStatus.CREATED).body(departmentService.create(department));
    }
}
