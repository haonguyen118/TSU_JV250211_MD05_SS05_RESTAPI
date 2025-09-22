package ra.tsu_jv250211_md05_ss05.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ra.tsu_jv250211_md05_ss05.model.dto.EnrollmentDto;
import ra.tsu_jv250211_md05_ss05.model.entity.Course;
import ra.tsu_jv250211_md05_ss05.model.entity.Enrollment;
import ra.tsu_jv250211_md05_ss05.model.entity.Student;
import ra.tsu_jv250211_md05_ss05.repository.CourseRepository;
import ra.tsu_jv250211_md05_ss05.repository.EnrollmentRepository;
import ra.tsu_jv250211_md05_ss05.repository.StudentRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EnrollmentService {
    private final EnrollmentRepository enrollmentRepository;

    private final StudentRepository studentRepository;

    private final CourseRepository courseRepository;

    public Enrollment findById(long id) {
        return enrollmentRepository.findById(id).orElse(null);
    }

    public List<Enrollment> findAll() {
        return enrollmentRepository.findAll();
    }

    public Enrollment convertToDto(EnrollmentDto enrollmentDto) {
        Enrollment enrollment = new Enrollment();
        Student student = studentRepository.findById(enrollmentDto.getStudentId()).orElse(null);
        student.setId(enrollmentDto.getStudentId());
        Course course = courseRepository.findById(enrollmentDto.getCourseId()).orElse(null);
        course.setId(enrollmentDto.getCourseId());
        if(enrollmentDto.getCourseId() == null || enrollmentDto.getStudentId() == null){
            throw new IllegalArgumentException("Mã sinh viên và mã khóa học không tồn tại");
        }
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setEnrollmentDate(enrollmentDto.getEnrollmentDate());
        return enrollment;
    }

    public Enrollment save(Enrollment enrollment) {
       return  enrollmentRepository.save(enrollment);
    }

    public void deleteById(long id) {
        enrollmentRepository.deleteById(id);
    }
    public Enrollment update(Enrollment enrollment, Long id) {
        Enrollment oldEnrollment = findById(id);
        if (oldEnrollment != null) {
          oldEnrollment.setCourse(enrollment.getCourse());
          oldEnrollment.setStudent(enrollment.getStudent());
          oldEnrollment.setEnrollmentDate(enrollment.getEnrollmentDate());
          enrollmentRepository.save(oldEnrollment);
          return oldEnrollment;
        }
        return null;
    }
}
