package org.main.tokenbasedsecurity;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

@Component
public class JwtToken {

    @Value("${jwt.token.validity}")
    private long JWT_VALIDITY;
    @Value("${jwt.secret}")
    private String SECRET_KEY;
    public String generateToken(UserDetails userDetails){
        ArrayList<String> role = new ArrayList<>();
        for (GrantedAuthority grantedAuthority : userDetails.getAuthorities()) {
            role.add(grantedAuthority.getAuthority());
        }

        HashMap<String, Object> claim = new HashMap<>();
        claim.put("roles",role);

        String token = Jwts.builder()
                .claims(claim)
                .subject(userDetails.getUsername())
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + JWT_VALIDITY * 1000))
                .signWith(getKey(), Jwts.SIG.HS512)
                .compact();
        return token;
    }

    // ===================== Token Mining ===================================

    private SecretKey getKey(){
        byte[] bytes = SECRET_KEY.getBytes();
        SecretKey key = Keys.hmacShaKeyFor(bytes);
        return key;
    }

    public Jws<Claims> getAllClaimFromToken(String token) {
        JwtParserBuilder parser = Jwts.parser();
        Jws<Claims> claimsJws = parser.verifyWith(getKey()).build().parseSignedClaims(token);
        return claimsJws;
    }

    public String getUsernameFromToken(String token){
        return getAllClaimFromToken(token).getPayload().getSubject();
    }

    public boolean isExpired(String token){
        Date expiration = getAllClaimFromToken(token).getPayload().getExpiration();
        return expiration.before(new Date());
    }

}
