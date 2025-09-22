package ra.tsu_jv250211_md05_ss05.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.tsu_jv250211_md05_ss05.model.entity.Department;
import ra.tsu_jv250211_md05_ss05.service.DepartmentService;

import java.util.List;

@RestController
@RequestMapping("api/v1/departments")
public class DepartmentController {
    @Autowired
    private DepartmentService departmentService;

    @GetMapping
    public ResponseEntity<List<Department>> findAll() {
        return new ResponseEntity<>(
                departmentService.findAll(), HttpStatus.OK
        );
    }

    @PostMapping("/add")
    public ResponseEntity<Department> create(@RequestBody Department department) {
        Department newDepartment = departmentService.save(department);
        return new ResponseEntity<>(newDepartment, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Department> update(@PathVariable Long id, @RequestBody Department department) {
        Department updateDpartment = departmentService.update(department, id);
        return new ResponseEntity<>(updateDpartment, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Department> delete(@PathVariable Long id) {
        departmentService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
