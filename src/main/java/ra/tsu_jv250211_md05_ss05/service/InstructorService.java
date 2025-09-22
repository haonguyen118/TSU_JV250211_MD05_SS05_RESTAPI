package ra.tsu_jv250211_md05_ss05.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.tsu_jv250211_md05_ss05.model.entity.Instructor;
import ra.tsu_jv250211_md05_ss05.repository.InstructorRepository;

import java.util.List;

@Service
public class InstructorService {

    @Autowired
    private InstructorRepository instructorRepository;

    public List<Instructor> getInstructors(){
        return instructorRepository.findAll();
    }

    public Instructor getInstructorById(Long id){
        return instructorRepository.findById(id).orElse(null);
    }

    public Instructor saveInstructor(Instructor instructor){
        return instructorRepository.save(instructor);
    }

    public Instructor updateInstructor(Instructor instructor, Long id){
        Instructor updatedInstructor = getInstructorById(id);
        if(updatedInstructor != null){
            updatedInstructor.setName(instructor.getName());
            updatedInstructor.setEmail(instructor.getEmail());
            updatedInstructor.setDepartment(instructor.getDepartment());
            return instructorRepository.save(updatedInstructor);
        }else {
            return null;
        }
    }
    public void deleteInstructor(Long id){
        instructorRepository.deleteById(id);
    }
}
