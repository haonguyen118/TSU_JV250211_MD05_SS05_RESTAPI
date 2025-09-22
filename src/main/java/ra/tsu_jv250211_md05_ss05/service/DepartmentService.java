package ra.tsu_jv250211_md05_ss05.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.tsu_jv250211_md05_ss05.model.entity.Department;
import ra.tsu_jv250211_md05_ss05.repository.DepartmentRepository;

import java.util.List;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    public List<Department> findAll() {
        return departmentRepository.findAll();
    }

    public Department findById(Long id) {
        return departmentRepository.findById(id).orElse(null);
    }

    public Department save(Department department) {
        return departmentRepository.save(department);
    }

    public void deleteById(Long id) {
        departmentRepository.deleteById(id);
    }

    public Department update(Department department, Long id) {
        Department oldDepartment = findById(id);
        if (oldDepartment != null) {
            oldDepartment.setDepartmentName(department.getDepartmentName());
            oldDepartment.setId(department.getId());
            oldDepartment.setDescription(department.getDescription());
            return departmentRepository.save(oldDepartment);
        }
        return null;
    }

}
