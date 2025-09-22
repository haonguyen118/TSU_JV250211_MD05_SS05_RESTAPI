package ra.tsu_jv250211_md05_ss05.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.tsu_jv250211_md05_ss05.model.entity.Instructor;
import ra.tsu_jv250211_md05_ss05.service.InstructorService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/instructors")
public class InstructorController {
    @Autowired
    private InstructorService instructorService;

    @GetMapping
    public ResponseEntity<List<Instructor>> getAllInstructors() {
        return new ResponseEntity<>(
                instructorService.getInstructors(), HttpStatus.OK
        );
    }

    @PostMapping("/add")
    public ResponseEntity<Instructor> addInstructor(@RequestBody Instructor instructor) {
        return new ResponseEntity<>(
                instructorService.saveInstructor(instructor), HttpStatus.CREATED
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<Instructor> updateInstructor(@PathVariable Long id, @RequestBody Instructor instructor) {
        return new ResponseEntity<>(
                instructorService.updateInstructor(instructor, id), HttpStatus.OK
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Instructor> deleteInstructor(@PathVariable Long id) {
        instructorService.deleteInstructor(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
