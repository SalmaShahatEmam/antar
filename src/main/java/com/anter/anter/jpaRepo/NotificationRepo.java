package com.anter.anter.jpaRepo;

import com.anter.anter.model.notifications.Notification;
import com.anter.anter.model.users.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface NotificationRepo extends JpaRepository<Notification,Long> {
    List<Notification> findByUser(User user);


    List<Notification> findByUserAndIsRead(User user, boolean isRead);

    Optional<Notification> findByIdAndUser(Long id, User user);
}
