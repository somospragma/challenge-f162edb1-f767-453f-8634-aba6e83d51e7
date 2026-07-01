package com.fintech.payment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.fintech.payment.client.ExternalServiceClient;
import com.fintech.payment.dto.PaymentRequest;
import com.fintech.payment.dto.PaymentResponse;

@RestController
public class PaymentService {

    @Autowired
    private ExternalServiceClient externalServiceClient;

    @PostMapping("/processPayment")
    public PaymentResponse processPayment(@RequestBody PaymentRequest paymentRequest) {
        // Lógica de procesamiento de pago
        return externalServiceClient.callExternalService(paymentRequest);
    }
}