package com.fintech.payment.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.fintech.payment.dto.PaymentRequest;
import com.fintech.payment.dto.PaymentResponse;

@FeignClient(name = "external-service", url = "http://localhost:8080")
public interface ExternalServiceClient {

    @PostMapping("/processPayment")
    PaymentResponse callExternalService(@RequestBody PaymentRequest paymentRequest);
}