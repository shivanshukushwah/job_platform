package com.example.job_platform.Security;
import org.springframework.stereotype.Component;
import java.util.Date;
import com.example.job_platform.Enum.Role;
import io.jsonwebtoken.Jwts;
@Component
public class JWTutil {
 
    private final String SECRET_KEY = "zidioSecurityKey";
    private final long EXPIRATION_TIME = 86400000; // 1 day in milliseconds

    public String generateToken(String email, Role role) {
        return jwts.builder().setSubject(email)
                .claim("role", role.name())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(SignatureAlgorithm.HS512, SECRET)
                .compact();
    }
    public String getEmailfromToken(String token) {
        return getClaims(token).getSubject();
    }
    public Claims getClaims(String token) {
        return Jwts.parser().setSigningKey(SECRET).parseClaimsJws(token).getBody();
    }
    public boolean validateToken(String token) {`
        try {
            getClaims(String token);
            return true;
        } catch (Exception e) {
            return false;
        }
        
    }
}
