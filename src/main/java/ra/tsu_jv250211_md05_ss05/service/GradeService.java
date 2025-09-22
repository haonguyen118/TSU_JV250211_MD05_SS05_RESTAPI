package ra.tsu_jv250211_md05_ss05.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import ra.tsu_jv250211_md05_ss05.model.dto.GradeDto;
import ra.tsu_jv250211_md05_ss05.model.entity.Course;
import ra.tsu_jv250211_md05_ss05.model.entity.Grade;
import ra.tsu_jv250211_md05_ss05.model.entity.Student;
import ra.tsu_jv250211_md05_ss05.repository.GradeRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GradeService {

    private final CourseService courseService;

    private final StudentService studentService;

    private final GradeRepository gradeRepository;

    public List<Grade> findAll( ) {
        return gradeRepository.findAll();
    }

    public Grade findById(Long id) {
        return gradeRepository.findById(id).orElse(null);
    }

    public Grade convertToDto(GradeDto gradeDto) {
        Grade grade = new Grade();
        Student student = studentService.findById(gradeDto.getStudentId());
        student.setId(gradeDto.getStudentId());

        Course course =  courseService.findCourseById(gradeDto.getCourseId());
        course.setId(gradeDto.getCourseId());

        if (gradeDto.getCourseId() == null || gradeDto.getStudentId() == null) {
            throw new RuntimeException("mã khóa học và mã sinh viên không được null");
        }
        grade.setCourse(course);
        grade.setStudent(student);
        grade.setScore(gradeDto.getScore());
        return grade;
    }

    public Grade saveGrade(Grade grade) {
        return gradeRepository.save(grade);
    }

    public Grade updateGrade(Grade grade, Long id) {
        Grade gradeUpdate = findById(id);
        if (grade != null) {
            gradeUpdate.setScore(grade.getScore());
            gradeUpdate.setCourse(grade.getCourse());
            gradeUpdate.setStudent(grade.getStudent());
            gradeRepository.save(gradeUpdate);
            return gradeUpdate;
        }
        return null;
    }

    public void deleteById(Long id) {
        gradeRepository.deleteById(id);
    }
}
