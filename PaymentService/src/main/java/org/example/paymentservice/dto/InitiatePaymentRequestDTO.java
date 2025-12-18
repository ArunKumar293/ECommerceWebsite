package org.example.paymentservice.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InitiatePaymentRequestDTO {

    private Long amount;
    private String orderId;
    private String phoneNumber;
    private String email;
    private String name;

}
