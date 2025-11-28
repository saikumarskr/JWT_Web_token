package security.spring.jwt.JWT.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;
import security.spring.jwt.JWT.Entity.AuthRequest;
import security.spring.jwt.JWT.Utill.JWTUtil;

@RestController
@RequestMapping("/jwt")
public class AuthjwtController {
    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    JWTUtil jwtUtil;

    @GetMapping("/authenticate")
    public String generateToken(@RequestBody AuthRequest authRequest){
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword())
            );

            return jwtUtil.generateToken(authRequest.getUsername());
        }

        catch (Exception e){
            throw  e;
        }
    }

    @GetMapping("/over")
    public void over(){
        System.out.println("we got it ");
    }


}
