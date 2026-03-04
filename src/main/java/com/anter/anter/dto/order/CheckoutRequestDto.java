package com.anter.anter.dto.order;

import com.anter.anter.model.order.enums.PaymentMethod;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CheckoutRequestDto {
    @NotNull(message = "Cart ID is required")
    private Long cartId;

    @NotNull(message = "Payment method is required")
    private PaymentMethod paymentMethod;

    // For Credit Card payments (only if paymentMethod is CREDIT_CARD)
    private String creditCardNumber;
    private String expiryDate; // MM/YY
    private String cvv;
    private String cardHolderName;
    @NotNull(message = "Shipping address ID is required")
    private String addressName;
    // Reference to user's saved AddressDetails
    private String shippingCountry;
    private String shippingRecipientName;
    private String shippingPhoneNumber;
    private String customerNotes;
}
