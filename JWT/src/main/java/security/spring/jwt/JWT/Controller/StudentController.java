package security.spring.jwt.JWT.Controller;


import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import security.spring.jwt.JWT.Entity.Student;
import security.spring.jwt.JWT.Service.StudentService;

import java.util.Optional;

@RestController
@RequestMapping("/student")
@Data
public class StudentController {
    @Autowired
    public StudentService studentService;


    // GET by ID
    @GetMapping("/info/{id}")
    @PreAuthorize("hasAuthority('READ')")
    public Optional<Student> getInfo(@PathVariable int id) {
        return studentService.Byid(id);
    }

    // UPDATE
    @PutMapping("/update")
    @PreAuthorize("hasRole('ADMIN')")
   // @PreAuthorize("hasanyRole('ADMIN','USER')")
    public void update(@RequestBody Student student) {
        studentService.Update(student);
        System.out.println("Updated in database");
    }

    // DELETE by ID
    @DeleteMapping("/del/{id}")
    public void delete(@PathVariable int id) {
        studentService.delete(id);
    }
}
