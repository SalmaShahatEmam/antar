package com.anter.anter.controller.paymentController;
import com.anter.anter.dto.order.PaymentWebhookDto;
import com.anter.anter.service.orderService.OrderService;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@ConditionalOnProperty(
        value = "spring.kafka.enabled",
        havingValue = "false",
        matchIfMissing = false
)
@RestController
@RequestMapping("/payments/webhook")
public class PaymentWebhookController {

    private final OrderService salesOrderService;

    public PaymentWebhookController(OrderService salesOrderService) {
        this.salesOrderService = salesOrderService;
    }

    @PostMapping
    public ResponseEntity<String> handlePaymentConfirmation(@RequestBody PaymentWebhookDto payload) {
        if ("SUCCESS".equalsIgnoreCase(payload.getPaymentStatus())) {
            try {
                // استدعاء الدالة التي تُعالج الدفع الناجح
                salesOrderService.processSuccessfulPayment(payload.getOrderId());
                return ResponseEntity.ok("Payment confirmed and processed successfully.");
            } catch (Exception e) {
                return ResponseEntity.status(500).body("Error processing payment: " + e.getMessage());
            }
        } else {
            return ResponseEntity.ok("Payment not successful. Status: " + payload.getPaymentStatus());
        }
    }
}
