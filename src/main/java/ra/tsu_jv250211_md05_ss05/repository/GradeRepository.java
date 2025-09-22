package ra.tsu_jv250211_md05_ss05.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import ra.tsu_jv250211_md05_ss05.model.entity.Enrollment;
import ra.tsu_jv250211_md05_ss05.model.entity.Grade;

public interface GradeRepository extends JpaRepository<Grade, Long> {

}
