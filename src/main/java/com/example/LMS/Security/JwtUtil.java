//package com.example.LMS.Security;
//
//import com.example.LMS.Models.Users;
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.security.Keys;
//import org.springframework.stereotype.Component;
//
//import java.nio.charset.StandardCharsets;
//import java.security.Key;
//import java.util.Date;
//import java.util.HashMap;
//import java.util.Optional;
//
//@Component
//public class JwtUtil {
//    private final String SECRET_KEY = "shabana_secret_2025_key_1234567890@2025";
//    private final Key secretKey = Keys.hmacShaKeyFor(SECRET_KEY.getBytes(StandardCharsets.UTF_8));
//
//    public String generateToken(Users user1) {
//        Date now = new Date();
//        Date expiry = new Date(now.getTime() + 1000 * 60 * 60); // 1 hour
//
//        HashMap claims=new HashMap();
////        claims.put("email",user1.getEmail());
////        claims.put("name",user1.getName());
//
//        return Jwts.builder()
//                .setSubject(user1.getEmail())
//                //.setSubject(user1.getName())
//                .setIssuer("LMS App")
//                .setIssuedAt(now)
//                .setExpiration(expiry)
//                .claim("id", user1.getId())
//                .claim("role", user1.getRole())
//                .claim("name", user1.getName())
//                .signWith(secretKey)
//               // .setClaims(claims)
//                .compact();
//    }
//
//    public Claims extractAllClaims(String token) {
//        return Jwts.parser()
//                .setSigningKey(secretKey)
//                .build()
//                .parseClaimsJws(token)
//                .getBody();
//    }
//
//    public boolean isTokenValid(String token) {
//        try {
//            Jwts.parser()
//                    .setSigningKey(secretKey)
//                    .build()
//                    .parseClaimsJws(token);
//            return true;
//        } catch (Exception e) {
//            return false;
//        }
//    }
//
//
//    public int extractUserId(String token) {
//        return (int) extractAllClaims(token).get("id");
//    }
//    public String extractEmail(String token) {
//        return extractAllClaims(token).getSubject();
//    }
//
//    public String extractUserRole(String token) {
//        return (String) extractAllClaims(token).get("role");
//    }
//}

package com.example.LMS.Security;

import com.example.LMS.Models.Users;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    private final String SECRET_KEY = "shabana_secret_2025_key_1234567890@2025";
    private final Key secretKey = Keys.hmacShaKeyFor(SECRET_KEY.getBytes(StandardCharsets.UTF_8));

    // Generate Token
    public String generateToken(Users user) {
        return Jwts.builder()
                .setSubject(user.getEmail())
                .claim("role", user.getRole())
                .claim("id", user.getId())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
                .signWith(secretKey)
                .compact();
    }

    // Extract All Claims
    public Claims extractAllClaims(String token) {
        return Jwts.parser()
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    //  Extract Email
    public String extractEmail(String token) {
        return extractAllClaims(token).getSubject();
    }

    //  Extract Role
    public String extractRole(String token) {
        return extractAllClaims(token).get("role", String.class);
    }

    //  Validate Token (optional but clean)
    public boolean isTokenValid(String token) {
        try {
            extractAllClaims(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}




