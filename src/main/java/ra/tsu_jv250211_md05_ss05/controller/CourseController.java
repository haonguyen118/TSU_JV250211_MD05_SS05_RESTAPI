package ra.tsu_jv250211_md05_ss05.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.tsu_jv250211_md05_ss05.model.entity.Course;
import ra.tsu_jv250211_md05_ss05.service.CourseService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/courses")
public class CourseController {
    @Autowired
    private CourseService courseService;

    @GetMapping
    public ResponseEntity<List<Course>> findAll(){
        return new ResponseEntity<>(
                courseService.getAllCourses(), HttpStatus.OK
        );
    }

    @PostMapping("/add")
    public ResponseEntity<Course> addCourse(@RequestBody Course course){
        return new ResponseEntity<>(courseService.addCourse(course), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Course> updateCourse(@PathVariable Long id, @RequestBody Course course){
        return new ResponseEntity<>(courseService.updateCourse(id, course), HttpStatus.OK);
    }

        @DeleteMapping("/{id}")
    public ResponseEntity<Course> deleteCourse(@PathVariable Long id){
       courseService.deleteCourse(id);
       return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
}
