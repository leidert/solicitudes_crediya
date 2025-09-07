package co.com.tanos.r2dbc.postgres_adacters.jwt.adapter;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class JwtUtil {

    private final String secretKey = "1234567890qwertyuiop1234567890qwertyuiop1234567890qwertyuiop1234567890qwertyuiop1234567890qwertyuiop"; // mejor en application.yml

    public Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public String getUsername(String token) {
        return extractAllClaims(token).getSubject();
    }

    public List<String> getRoles(String token) {
        Object rolesClaim = extractAllClaims(token).get("roles");

        if (rolesClaim instanceof String roleStr) {
            // si viene como string, lo ponemos en lista de 1 elemento
            return List.of(roleStr);
        }

        if (rolesClaim instanceof List<?> roleList) {
            // si ya viene como lista
            return roleList.stream()
                    .map(Object::toString)
                    .toList();
        }

        return List.of();
    }

    public boolean isTokenValid(String token) {
        try {
            extractAllClaims(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
