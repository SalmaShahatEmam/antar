package com.anter.anter.service.notificationService.impl;

import com.anter.anter.dto.notification.NotificationDto;
import com.anter.anter.dto.user.messageModel.MessageToAll;
import com.anter.anter.mapper.NotificationMapper;
import com.anter.anter.model.notifications.Notification;
import com.anter.anter.model.order.SaleOrderItem;
import com.anter.anter.model.order.SalesOrder;
import com.anter.anter.model.users.User;
import com.anter.anter.jpaRepo.NotificationRepo;
import com.anter.anter.jpaRepo.UserRepo;
import com.anter.anter.service.notificationService.NotificationService;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.apache.kafka.common.errors.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.MailException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
@Service
public class NotificationServiceImpl implements NotificationService {

    @Autowired
    private JavaMailSender mailSender;
@Autowired
private UserRepo userRepo;
@Autowired
private NotificationRepo notificationRepository;
@Autowired
private NotificationMapper notificationMapper;



@Override
    public void sendOrderConfirmation(SalesOrder order) {
        String userEmail = order.getAccount().getUser().getEmail();
        String subject = "Order Confirmation: #" + order.getId() + " is confirmed!";
        String text = buildOrderConfirmationMessage(order);

        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage);

            mimeMessageHelper.setTo(userEmail==null?"not found":userEmail);
            mimeMessageHelper.setSubject(subject);
            mimeMessageHelper.setText(text);
            mailSender.send(mimeMessage);
            System.out.println("✅ Sent order confirmation email for Order #" + order.getId() + " to " + userEmail);

        } catch (MailException e) {
            System.err.println("❌ Failed to send order confirmation email: " + e.getMessage());
        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<NotificationDto> getNotificationsForUser(String email, Boolean isRead) {
        User user = userRepo.findByEmail(email).orElseThrow(() -> new RuntimeException("Don't found email"));
        if (isRead != null) {
            List<Notification> notification =  notificationRepository.findByUserAndIsRead(user, isRead);
           return   notificationMapper.toListDto(notification);
        }

        List<Notification> notification =  notificationRepository.findByUser(user);
        return notificationMapper.toListDto(notification);
    }

    @Override
    public MessageToAll markAsRead(Long id, String email) {
        User user = userRepo.findByEmail(email).orElseThrow(() -> new RuntimeException("Don't found email"));

        Notification notification = notificationRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new ResourceNotFoundException("Notification not found or does not belong to user."));

        notification.setRead(true);
        notificationRepository.save(notification);
        return new MessageToAll(" success Read notification");
    }

    @Override
    public MessageToAll markAllAsRead(String email) {
        User user = userRepo.findByEmail(email).orElseThrow(() -> new RuntimeException("Don't found email"));

        List<Notification> unreadNotifications = notificationRepository.findByUserAndIsRead(user, false);
        unreadNotifications.forEach(notification -> notification.setRead(true));
        notificationRepository.saveAll(unreadNotifications);
        return new MessageToAll(" success Read all notification");

    }

    @Override
    public MessageToAll markAsUnread(Long id, String email) {
        User user = userRepo.findByEmail(email).orElseThrow(() -> new RuntimeException("Don't found email"));
        Notification notification = notificationRepository.findByIdAndUser(id, user)
                .orElseThrow(() -> new ResourceNotFoundException("Notification not found or does not belong to user."));

        notification.setRead(false);
        notificationRepository.save(notification);
        return new MessageToAll(" success un read notification");

    }

    @Override
    public MessageToAll saveNotification(NotificationDto notificationDto, String email) {
        try{
            User user = userRepo.findByEmail(email).orElseThrow(() -> new RuntimeException("Don't found email"));
            Notification notification=   notificationMapper.toCore(notificationDto);
            notification.setUser(user);
            notificationRepository.save(notification);
           NotificationDto notificationDto1 =  notificationMapper.toDto(notification);
           return new MessageToAll<>("Sent notification",notificationDto1);
        }catch (Exception e){
            throw new RuntimeException("Saved notification");
        }
    }

    @Override
    public void sendShipmentNotification(SalesOrder order) {
        String userEmail = order.getAccount().getUser().getEmail();
        String subject = "Your Order #" + order.getId() + " Has Shipped!";
        String text = buildShipmentMessage(order);

        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage);
            mimeMessageHelper.setTo(userEmail);
            mimeMessageHelper.setSubject(subject);
            mimeMessageHelper.setText(text);
            mailSender.send(mimeMessage);
            System.out.println("✅ Sent shipment notification email for Order #" + order.getId() + " to " + userEmail);
        } catch (MailException e) {
            System.err.println("❌ Failed to send shipment notification email: " + e.getMessage());
        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }
    }

    private String buildOrderConfirmationMessage(SalesOrder order) {
        StringBuilder content = new StringBuilder();
        content.append("Hello ").append(order.getAccount().getBusinessName()).append(",\n\n");
        content.append("Thank you for your order! Your order #").append(order.getId()).append(" has been successfully placed.\n");
        content.append("You can view your order details here: [link_to_order_details]\n\n");
        content.append("Order Summary:\n");
        appendItemsList(content, order.getItems());
        content.append("\nOrder Total: $").append(order.getFinalAmount()).append("\n");
        content.append("Payment Method: ").append(order.getPayment().getPaymentType()).append("\n\n");
        content.append("We will send you another email when your order has been approved and shipped.\n\n");
        content.append("Best regards,\n");
        content.append("Your Company");
        return content.toString();
    }

    private String buildShipmentMessage(SalesOrder order) {
        StringBuilder content = new StringBuilder();
        content.append("Hello ").append(order.getAccount().getBusinessName()).append(",\n\n");
        content.append("Great news! Your order #").append(order.getId()).append(" has been approved and is now on its way to you.\n\n");

        // Ensure shipment and tracking number exist before trying to access them
        if (order.getShipment() != null) {
            content.append("The tracking number for your shipment is: ").append(order.getShipment().get(0).getTrackingNumber()).append("\n");
            content.append("You can track your package here: [link_to_tracking_provider]\n\n");
        } else {
            content.append("Your package is ready for shipment. We will provide tracking details shortly.\n\n");
        }

        content.append("Items in this shipment:\n");
        appendItemsList(content, order.getItems());
        content.append("\nThank you for shopping with us!\n");
        content.append("Best regards,\n");
        content.append("Your Company");
        return content.toString();
    }



    @Override
    public void sendBackorderFulfillmentNotification(SalesOrder order, List<SaleOrderItem> fulfilledItems,String outcome) throws IOException {
        String userEmail = order.getAccount().getUser().getEmail();
        String subject;
        String text;

        BigDecimal totalFulfilledAmount = fulfilledItems.stream()
                .map(SaleOrderItem::getTotalPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        switch (outcome) {
            case "SUCCESSFUL_WALLET_PAY":
                subject = "Confirmation: Automatic Payment for Order #" + order.getId();
                text = buildWalletSuccessMessage(order, fulfilledItems, totalFulfilledAmount);
                break;
            case "ADDED_TO_TERMS":
                subject = "Update: Order #" + order.getId() + " - New Invoice";
                text = buildTermsMessage(order, fulfilledItems, totalFulfilledAmount);
                break;
            case "PAYMENT_REQUIRED":
                subject = "Action Required: Order #" + order.getId() + " - Items Ready for Payment";
                //in test
                text = buildPaymentRequiredMessage(order, fulfilledItems, totalFulfilledAmount);

                break;
            default:
                subject = "Update regarding your Order #" + order.getId();
                text = "Hello, a portion of your backordered items is now ready. Please check your account for more details.";
                break;
        }

        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(mimeMessage);
            mimeMessageHelper.setSubject(subject);
            mimeMessageHelper.setText(text);
            mimeMessageHelper.setTo(userEmail);
            mailSender.send(mimeMessage);
            System.out.println("✅ Sent backorder fulfillment notification: " + outcome + " to " + userEmail);
        } catch (MailException e) {
            System.err.println("❌ Failed to send email: " + e.getMessage());
        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }
    }

    private String buildWalletSuccessMessage(SalesOrder order, List<SaleOrderItem> fulfilledItems, BigDecimal amount) {
        StringBuilder content = new StringBuilder();
        content.append("Hello,\n\n");
        content.append("We're pleased to inform you that a portion of your Order #").append(order.getId()).append(" is now ready to ship.\n");
        content.append("The amount of ").append(amount).append(" has been automatically deducted from your wallet balance.\n\n");
        content.append("Details of the items:\n");
        appendItemsList(content, fulfilledItems);
        content.append("\nYour order will be prepared for shipment shortly.\n");
        content.append("Thank you for your business!\n");
        return content.toString();
    }

    private String buildTermsMessage(SalesOrder order, List<SaleOrderItem> fulfilledItems, BigDecimal amount) {
        StringBuilder content = new StringBuilder();
        content.append("Hello,\n\n");
        content.append("We're pleased to inform you that a portion of your Order #").append(order.getId()).append(" is now ready to ship.\n");
        content.append("The amount of ").append(amount).append(" has been added to your current invoice, as per your terms agreement.\n\n");
        content.append("Details of the items:\n");
        appendItemsList(content, fulfilledItems);
        content.append("\nYour order will be prepared for shipment shortly.\n");
        content.append("Thank you for your business!\n");
        return content.toString();
    }

    private String buildPaymentRequiredMessage(SalesOrder order, List<SaleOrderItem> fulfilledItems, BigDecimal amount) {
        StringBuilder content = new StringBuilder();
        content.append("Hello,\n\n");
        content.append("We're pleased to inform you that a portion of your Order #").append(order.getId()).append(" is now ready to ship.\n");
        content.append("The amount of ").append(amount).append(" is due to fulfill this part of your order.\n");
        content.append("Please complete your payment by clicking on the following link: \n");
        content.append("https://your-payment-gateway.com/pay/order-").append(order.getId()).append("?partial=true\n\n");
        content.append("Details of the items:\n");
        appendItemsList(content, fulfilledItems);
        content.append("\nThank you for your business!\n");
        return content.toString();
    }

    private void appendItemsList(StringBuilder content, List<SaleOrderItem> items) {
        if (items == null) {
            return;
        }
        items.forEach(item -> {
            if (item == null) {
                return;
            }

            String productName = "Unknown Product";
            if (item.getProduct() != null && item.getProduct().getItemName() != null) {
                productName = item.getProduct().getItemName();
            }

            int quantity = 0;
            if (item.getQuantity() != null) {
                quantity = item.getQuantity();
            }

            BigDecimal totalPrice = BigDecimal.ZERO;
            if (item.getTotalPrice() != null) {
                totalPrice = item.getTotalPrice();
            }

            content.append("- ").append(productName)
                    .append(", Quantity: ").append(quantity)
                    .append(", Price: ").append(totalPrice).append("\n");
        });
    }
}
