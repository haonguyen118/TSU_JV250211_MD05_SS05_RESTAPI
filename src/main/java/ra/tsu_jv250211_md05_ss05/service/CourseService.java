package ra.tsu_jv250211_md05_ss05.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;
import ra.tsu_jv250211_md05_ss05.model.entity.Course;
import ra.tsu_jv250211_md05_ss05.repository.CourseRepository;

import java.util.List;

@Service
public class CourseService {
    @Autowired
    private CourseRepository courseRepository;


    public List<Course> getAllCourses(){
        return courseRepository.findAll();
    }


    public Course addCourse( Course course){
        return courseRepository.save(course);
    }

    public Course findCourseById(Long id){
        return courseRepository.findById(id).orElse(null);
    }


    public Course updateCourse( Long id,  Course course){
        Course updateCourse = findCourseById(id);
        if(updateCourse != null){
            updateCourse.setCourseName(course.getCourseName());
            updateCourse.setDescription(course.getDescription());
            updateCourse.setDuration(course.getDuration());
            return courseRepository.save(updateCourse);
        }else {
            return null;
        }

    }

    public void deleteCourse(Long id){
        courseRepository.deleteById(id);
    }
}
