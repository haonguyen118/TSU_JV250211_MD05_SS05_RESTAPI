package ra.tsu_jv250211_md05_ss05.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.tsu_jv250211_md05_ss05.model.dto.GradeDto;
import ra.tsu_jv250211_md05_ss05.model.entity.Grade;
import ra.tsu_jv250211_md05_ss05.service.GradeService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/grades")
@RequiredArgsConstructor
public class GradeController {
    private final GradeService gradeService;

    @GetMapping
    public ResponseEntity<List<Grade>> getAllGrades(){
        return new ResponseEntity<>(gradeService.findAll(), HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<Grade> addGrade(@RequestBody GradeDto gradeDto) {
        Grade grade = gradeService.convertToDto(gradeDto);
        return new ResponseEntity<>(gradeService.saveGrade(grade), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Grade> updateGrade(@RequestBody GradeDto gradeDto, @PathVariable Long id) {
        Grade grade = gradeService.convertToDto(gradeDto);
        return new ResponseEntity<>(gradeService.updateGrade(grade, id), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Grade> deleteGrade(@PathVariable Long id) {
        gradeService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

}
