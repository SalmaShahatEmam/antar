package com.anter.anter.mapper;

import com.anter.anter.dto.notification.NotificationDto;
import com.anter.anter.model.notifications.Notification;
import org.mapstruct.IterableMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import java.util.*;
@Mapper(componentModel = "spring")
public interface NotificationMapper {
    @Named("notificationDto")

    @Mapping(target = "userId",source = "user.id")
 NotificationDto toDto(Notification notification);
    @Named("notificationCore")
   @Mapping(target = "user",ignore = true)
    Notification toCore(NotificationDto notificationDto);
    @IterableMapping(qualifiedByName = "notificationDto")
    List<NotificationDto> toListDto(List<Notification> notifications);

}
