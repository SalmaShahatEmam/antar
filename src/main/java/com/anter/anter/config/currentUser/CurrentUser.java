package com.anter.anter.config.currentUser;

import com.anter.anter.model.users.User;
import org.springframework.security.core.context.SecurityContextHolder;

public class CurrentUser {
    public static User get() {
        return (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }
}
