package com.anter.anter.service.orderService.strategy;

import com.anter.anter.dto.order.CheckoutRequestDto;
import com.anter.anter.model.order.Payment;
import com.anter.anter.model.order.SalesOrder;
import com.anter.anter.model.order.enums.PaymentMethod;
import com.anter.anter.model.order.enums.PaymentStatus;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
@Component
public class CreditCardPaymentProcessor implements PaymentProcessor{
    @Override
    public PaymentMethod providePaymentMethod() {
        return PaymentMethod.CREDIT_CARD;
    }

    @Override
    public Payment perocessPayment(SalesOrder order, BigDecimal amount, CheckoutRequestDto requestDto) {
        if (requestDto.getCreditCardNumber() == null || requestDto.getExpiryDate() == null || requestDto.getCvv() == null) {
            throw new RuntimeException("Missing payment details for order: " + order.getId());
        }
        boolean paymentSuccessful = simulateCreditCardTransaction(requestDto.getCreditCardNumber(), requestDto.getExpiryDate(),
                requestDto.getCvv(),amount);
        Payment payment = new Payment();
        payment.setOrder(order);
        payment.setPaymentType(PaymentMethod.CREDIT_CARD.name());
        payment.setAmount(amount);
        payment.setPaymentDate(LocalDateTime.now());
        payment.setTransactionId("CC_TRANS_" + System.currentTimeMillis());

        if (paymentSuccessful) {
            payment.setPaymentStatus(PaymentStatus.PAID);
            order.setIsPaid(true);
        } else {
            payment.setPaymentStatus(PaymentStatus.FAILED);
            order.setIsPaid(false);
            throw new RuntimeException("Credit Card payment failed for order: " + order.getId());
        }
        return payment;
    }
    private boolean simulateCreditCardTransaction(String cardNumber, String expiryDate, String cvv, BigDecimal amount) {
        //resttemplate
        return cardNumber != null && cardNumber.startsWith("4") && !cardNumber.endsWith("0");

//        // 2. إرسال الطلب إلى بوابة الدفع
//        ResponseEntity<PaymentResponseDto> response = restTemplate.postForEntity(PAYMENT_GATEWAY_URL, request, PaymentResponseDto.class);
//
//        // 3. تحليل الرد
//        if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
//            PaymentResponseDto responseBody = response.getBody();
//            if ("success".equalsIgnoreCase(responseBody.getStatus())) {
//                payment.setPaymentStatus(PaymentStatus.PAID);
//                payment.setTransactionId(responseBody.getTransactionId());
//                order.setIsPaid(true);
//                return payment;
//            }
//        }
//        // إذا كان الرد غير ناجح
//        payment.setPaymentStatus(PaymentStatus.FAILED);
//        order.setIsPaid(false);
//        throw new RuntimeException("Payment failed for order: " + order.getId() + ". Gateway message: " + response.getBody().getMessage());
//
//    } catch (HttpClientErrorException | HttpServerErrorException e) {
//        // التعامل مع أخطاء الاتصال
//        payment.setPaymentStatus(PaymentStatus.FAILED);
//        order.setIsPaid(false);
//        throw new RuntimeException("HTTP error during payment processing: " + e.getResponseBodyAsString(), e);
//    } catch (Exception e) {
//        // التعامل مع أي أخطاء أخرى
//        payment.setPaymentStatus(PaymentStatus.FAILED);
//        order.setIsPaid(false);
//        throw new RuntimeException("An error occurred during payment processing: " + e.getMessage(), e);
//    }
//}
    }
}
