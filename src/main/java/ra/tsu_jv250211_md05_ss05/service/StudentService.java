package ra.tsu_jv250211_md05_ss05.service;

import org.springframework.stereotype.Service;
import ra.tsu_jv250211_md05_ss05.model.entity.Student;
import ra.tsu_jv250211_md05_ss05.repository.StudentRepository;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public List<Student> findAll() {
        return this.studentRepository.findAll();
    }

    public Student findById(Long id) {
        return this.studentRepository.findById(id).orElse(null);
    }

    public Student save(Student student) {
        return this.studentRepository.save(student);
    }

    public void deleteById(Long id) {
        this.studentRepository.deleteById(id);
    }

    public Student update(Student student, Long id) {
        Student studentUpdate = findById(id);
        if (studentUpdate != null) {
            studentUpdate.setName(student.getName());
            studentUpdate.setEmail(student.getEmail());
            studentUpdate.setPhoneNumber(student.getPhoneNumber());
            studentRepository.save(studentUpdate);
            return student;
        }
        return null;

    }
}
