package org.example.paymentservice.controllers;

import org.example.paymentservice.dto.InitiatePaymentRequestDTO;
import org.example.paymentservice.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping
    public String initiatePayment(@RequestBody InitiatePaymentRequestDTO requestDTO) {
        return paymentService.initiatePayment(
                requestDTO.getAmount(),
                requestDTO.getOrderId(),
                requestDTO.getPhoneNumber(),
                requestDTO.getName(),
                requestDTO.getEmail()
        );
    }
}
