package security.spring.jwt.JWT.Utill;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JWTUtil {

    private final String SECRET = "MY-NAME-IS-SAIKUMAR-I-AM-AN-JAVA-BACKEND-DEVELOPER";
    private final SecretKey key= Keys.hmacShaKeyFor(SECRET.getBytes());
    public String generateToken( String username ){
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+1000*60*60))// 1 hour
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }
    public Claims extractClaims(String token){
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public String extractUsername(String token){
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody().getSubject();
    }
    public boolean validateToken(String username, UserDetails userDetails , String token){
        //TODO - check if username is same as username in userDetails
        //TODO - check if token is not expired
        return username.equals(userDetails.getUsername()) && !(isTokenExpired(token));
    }

    private boolean isTokenExpired(String token) {
        return  extractClaims(token).getExpiration().before(new Date());
    }

}
