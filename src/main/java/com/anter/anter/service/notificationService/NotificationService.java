package com.anter.anter.service.notificationService;

import com.anter.anter.dto.notification.NotificationDto;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.model.notifications.Notification;
import com.anter.anter.model.order.SaleOrderItem;
import com.anter.anter.model.order.SalesOrder;

import java.io.IOException;
import java.util.*;
public interface NotificationService {
    void sendBackorderFulfillmentNotification(SalesOrder salesOrder, List<SaleOrderItem> saleOrderItems,String message) throws IOException;
    public void sendShipmentNotification(SalesOrder order);
    public void sendOrderConfirmation(SalesOrder order);

    List<NotificationDto> getNotificationsForUser(String email, Boolean isRead);

    MessageToAll markAsRead(Long id, String email);

    MessageToAll markAllAsRead(String email);

    MessageToAll markAsUnread(Long id, String email);

    MessageToAll saveNotification(NotificationDto notificationDto,String email);
}
