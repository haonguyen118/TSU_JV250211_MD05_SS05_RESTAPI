package ra.tsu_jv250211_md05_ss05.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.tsu_jv250211_md05_ss05.model.dto.EnrollmentDto;
import ra.tsu_jv250211_md05_ss05.model.entity.Enrollment;
import ra.tsu_jv250211_md05_ss05.service.EnrollmentService;

import java.util.List;

@RestController
@RequestMapping("/enrollments")
@RequiredArgsConstructor
public class EnrollmentController {
    private final EnrollmentService enrollmentService;

    @GetMapping
    public ResponseEntity<List<Enrollment>> findAll() {
        return ResponseEntity.ok(enrollmentService.findAll());
    }

    @PostMapping("/add")
    public ResponseEntity<Enrollment> save(@RequestBody EnrollmentDto enrollmentDto) {
        Enrollment enrollment = enrollmentService.convertToDto(enrollmentDto);
        return ResponseEntity.ok(enrollmentService.save(enrollment));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Enrollment> update(@PathVariable Long id, @RequestBody EnrollmentDto enrollmentDto) {
        Enrollment enrollment = enrollmentService.convertToDto(enrollmentDto);
        return ResponseEntity.ok(enrollmentService.update(enrollment,id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        enrollmentService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
