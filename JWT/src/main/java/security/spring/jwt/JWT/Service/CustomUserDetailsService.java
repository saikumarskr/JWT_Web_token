package security.spring.jwt.JWT.Service;

import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import security.spring.jwt.JWT.Entity.User;
import security.spring.jwt.JWT.Repositry.Userrepo;

@Service
@Data
public class CustomUserDetailsService implements UserDetailsService {
    @Autowired
    Userrepo userrepo;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
         User user = userrepo.findByUsername(username);
        if (user.getUsername() == null) {
            throw new UsernameNotFoundException("User not found: " + username);
        }
        return user;
    }
}
