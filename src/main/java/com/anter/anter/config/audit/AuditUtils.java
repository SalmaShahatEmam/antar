package com.anter.anter.config.audit;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;

public class AuditUtils {
    public static String getCurrentUsername() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() && !"anonymousUser".equals(auth.getPrincipal())) {
            Object principal = auth.getPrincipal();
            if (principal instanceof UserDetails) {
                return ((UserDetails) principal).getUsername();
            } else if (principal instanceof com.anter.anter.model.users.User) {
                return ((com.anter.anter.model.users.User) principal).getEmail();
            } else if (principal instanceof String) {
                return principal.toString();
            }
        }
        return "SYSTEM";
    }

}
