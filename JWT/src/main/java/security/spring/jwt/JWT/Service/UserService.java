package security.spring.jwt.JWT.Service;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import security.spring.jwt.JWT.Entity.Role;
import security.spring.jwt.JWT.Entity.User;
import security.spring.jwt.JWT.Repositry.Userrepo;

import java.util.List;

@Service
@Data
public class UserService {
    @Autowired
    Userrepo userrepo;

    @Autowired
    public PasswordEncoder passwordEncoder;

    public void set(User user){
        String df =user.getPassword();
        user.setPassword(passwordEncoder.encode(df));
        userrepo.save(user);
    }

//    public void add(String username , String password){
//        String role ="Admin";
//        User use  = new User(1,username,password, Role.USER);
//        use.setPassword(passwordEncoder.encode(password));
//        userrepo.save(use);
//    }
public void add(String username, String password, Role role) {

    User user = new User();
    user.setUsername(username);
    user.setPassword(passwordEncoder.encode(password));
    user.setRole(role);

    userrepo.save(user);
}

    @Cacheable(value = "user",key = "#result")
    public List<User> get(){
        return userrepo.getAll();
    }

}
