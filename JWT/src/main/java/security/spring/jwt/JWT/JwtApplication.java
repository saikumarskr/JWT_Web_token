package security.spring.jwt.JWT;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;
import security.spring.jwt.JWT.Entity.Role;
import security.spring.jwt.JWT.Service.UserService;


@Cacheable
@SpringBootApplication
public class JwtApplication {

    public static void main(String[] args) {
        SpringApplication.run(JwtApplication.class, args);
    }
//    @Bean
//    CommandLineRunner init(UserService userService) {
//        return args -> {
//            userService.add("admin", "password123", Role.ADMIN);
//            System.out.println("Default admin user created!");
//        };
//    }

}

//    @Bean
//    CommandLineRunner init(UserService userService) {
//        return args -> {
//            userService.add("admin", "password123");
//        };
//    }


//
//{
//        "username": "user",
//        "password": "user1234"
//        }

