package security.spring.jwt.JWT.Service;

import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import security.spring.jwt.JWT.Entity.Student;
import security.spring.jwt.JWT.Repositry.Studentrepo;

import java.util.Optional;

@Service
@Data
public class StudentService {
    @Autowired
    public Studentrepo studentrepo;

    public String getname(int id){
        return studentrepo.getStudentDetails(id);
    }

    public void Update(Student student){
        studentrepo.save(student);
        System.out.println("Student updated Successfully");
    }

    public void delete (int id){
        studentrepo.deleteStudentById(id);
        System.out.println("Student with id = "+ id + " is deleted");
    }
    public Optional<Student> Byid(int id){
         return studentrepo.findById(id);
    }
}
