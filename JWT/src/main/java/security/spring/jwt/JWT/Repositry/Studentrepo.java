package security.spring.jwt.JWT.Repositry;
import java.util.*;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import security.spring.jwt.JWT.Entity.Student;

import java.util.Optional;

@Repository
public interface Studentrepo extends JpaRepository<Student,Integer> {
    @Override
    Optional<Student> findById(Integer id);

    @Query(value = "SELECT name FROM Student WHERE id = :id", nativeQuery = true)
    String getStudentDetails(@Param("id") Integer id);

    @Modifying
    @Transactional
    @Query(value = "DELETE FROM Student WHERE id = :id", nativeQuery = true)
    void deleteStudentById(@Param("id") Integer id);

}
