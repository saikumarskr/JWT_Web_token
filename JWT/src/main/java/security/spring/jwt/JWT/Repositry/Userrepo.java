package security.spring.jwt.JWT.Repositry;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import security.spring.jwt.JWT.Entity.User;

import java.util.List;
import java.util.Optional;
@Repository
public interface Userrepo extends JpaRepository<User, Integer> {
     User findByUsername(String username);
     @Query( value = "select * from user",nativeQuery = true)
    List<User> getAll();

}
