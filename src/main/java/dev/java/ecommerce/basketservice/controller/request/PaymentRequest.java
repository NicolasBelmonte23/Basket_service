package dev.java.ecommerce.basketservice.controller.request;

import dev.java.ecommerce.basketservice.enitty.PaymentMethod;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymentRequest {
    private PaymentMethod paymentMethod;
}
