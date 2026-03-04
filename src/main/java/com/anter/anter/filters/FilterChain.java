package com.anter.anter.filters;

import com.anter.anter.config.audit.AuditContextHolder;
import com.anter.anter.config.jwt.TokenHandler;
import com.anter.anter.model.role.Role;
import com.anter.anter.model.users.User;
import com.anter.anter.service.userService.auth.AuthService;
import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Objects;
import java.util.*;

@Component
public class FilterChain extends OncePerRequestFilter {
    @Autowired
    private TokenHandler tokenHandler;
    @Autowired
    private AuthService authService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, jakarta.servlet.FilterChain filterChain) throws ServletException, IOException {
     String token = request.getHeader("Authorization");
     if(token == null ||!containBearers(token)){
         response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Missing or invalid Authorization header");
         return;
     }
        String tokenParse = token.substring(7);
        try {
            if (!tokenHandler.verifyKey(tokenParse)) {
                response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Invalid Token");
                return;
            }
        } catch (ExpiredJwtException e) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Token Expired");
            return;
        }

        User user =  authService.checkEmailByToken(tokenParse);
     if(Objects.isNull(user)){
         response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "User not found");
         return;
     }
     List<GrantedAuthority> grantedAuthorityList = new ArrayList<>();
     for(Role role:user.getRoles()){
         SimpleGrantedAuthority simpleGrantedAuthority = new SimpleGrantedAuthority(role.getRole());
         grantedAuthorityList.add(simpleGrantedAuthority);
     }
        UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken
                = new UsernamePasswordAuthenticationToken(user,null,grantedAuthorityList);

        SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
        AuditContextHolder.setIpAddress(request.getRemoteAddr());
        AuditContextHolder.setDeviceInfo(request.getHeader("User-Agent"));
        AuditContextHolder.setCorrelationId(UUID.randomUUID().toString());
        filterChain.doFilter(request,response);
    }
    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
        String path = request.getRequestURI();
        return path.startsWith("/auth") || path.startsWith("/swagger") || path.startsWith("/v3/api-docs");
    }
    public Boolean containBearers(String token){
        if(token.startsWith("Bearer ")){
            return true;
        }else{
            return false;
        }
    }


}
