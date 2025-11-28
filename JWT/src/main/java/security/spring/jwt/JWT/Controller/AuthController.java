package security.spring.jwt.JWT.Controller;

import lombok.Data;
import lombok.Generated;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import security.spring.jwt.JWT.Entity.User;
import security.spring.jwt.JWT.Service.UserService;
import java.util.*;
@RestController
@Data
public class AuthController {
    @Autowired
    UserService userService;

    @PostMapping("/auth")
    public ResponseEntity<String> details(@RequestBody User user){
        userService.set(user);
        return ResponseEntity.ok("Your Data saved in database");

    }
    @GetMapping("/hello")
    public ResponseEntity<String> login(){
        return ResponseEntity.ok("Your are authenticated");
    }

    @GetMapping("/userDetails")
    public List<User> getUser(){
        return userService.get();
    }


}
