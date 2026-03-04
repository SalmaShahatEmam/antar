package com.anter.anter.config.jwt;

import com.anter.anter.jpaRepo.UserRepo;
import com.anter.anter.model.users.User;
import com.anter.anter.setting.TokenManagement;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.time.Duration;
import java.util.Date;
import java.util.Optional;

@Component
@Setter
@Getter
public class TokenHandler {

private JwtBuilder jwtBuilder;
private JwtParser jwtParser;
    private String key;
private Duration expD;


@Autowired
    TokenHandler(TokenManagement tokenManagement){
    this.key = tokenManagement.getKey();
    if (this.key == null) {
        throw new IllegalStateException("token-management.key is not configured");
    }
    Key key1 = Keys.hmacShaKeyFor(this.key.getBytes(StandardCharsets.UTF_8));
    expD = tokenManagement.getExpDir();
    jwtBuilder = Jwts.builder().signWith(key1);
    jwtParser = Jwts.parserBuilder().setSigningKey(key1).build();
}

 public String createKey(User user){
    Date issuesDate = new Date();
    Date expDate = Date.from(issuesDate.toInstant().plus(expD));
 return   jwtBuilder.setSubject(user.getEmail())
           .setIssuedAt(issuesDate)
           .setExpiration(expDate)
         .claim("accountType",user.getAccount().getAccountType())
           .compact();
 }
@Autowired
private UserRepo userRepo;
    public Boolean verifyKey(String key) {
        // 1. تحقق من أن التوكن مُوقَّع (signed)
        if (!jwtParser.isSigned(key)) {
            return false;
        }

        try {
            Claims claims = jwtParser.parseClaimsJws(key).getBody();

            Date expirationDate = claims.getExpiration();
            if (expirationDate.before(new Date())) {
                return false;
            }

            Optional<User> userOptional = userRepo.findByEmail(claims.getSubject());
            if (userOptional.isEmpty()) {
                return false;
            }

            User user = userOptional.get();
            String storedToken = user.getCurrentToken();

            return key.equals(storedToken);

        } catch (Exception e) {
            return false;
        }
    }
 public String getEmail(String key){
    Claims claims = jwtParser.parseClaimsJws(key).getBody();
   return claims.getSubject();
 }
 public String getAccountType(String key){
    Claims claims = jwtParser.parseClaimsJws(key).getBody();
    return claims.get("accountType", String.class);
 }
}
