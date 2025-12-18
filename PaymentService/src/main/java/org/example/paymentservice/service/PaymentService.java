package org.example.paymentservice.service;

import org.example.paymentservice.paymentgateways.IPaymentGateway;
import org.example.paymentservice.paymentgateways.PaymentGatewayStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    @Autowired
    private PaymentGatewayStrategy paymentGatewayStrategy;

    public String initiatePayment(Long amount,
                                 String orderId,
                                 String phoneNumber,
                                 String name,
                                 String email)
    {
        IPaymentGateway paymentGateway = paymentGatewayStrategy.getPaymentGateway();
        return paymentGateway.generatePaymentLink(amount, orderId, phoneNumber, name, email);
    }
}
