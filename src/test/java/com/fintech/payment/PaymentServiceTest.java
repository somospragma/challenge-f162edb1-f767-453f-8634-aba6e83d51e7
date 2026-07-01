package com.fintech.payment;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import com.fintech.payment.client.ExternalServiceClient;
import com.fintech.payment.dto.PaymentRequest;
import com.fintech.payment.dto.PaymentResponse;

@WebMvcTest(PaymentService.class)
class PaymentServiceTest {

    @Autowired
    private MockMvc mockMvc;

    @Mock
    private ExternalServiceClient externalServiceClient;

    @InjectMocks
    private PaymentService paymentService;

    @Test
    void testProcessPayment() throws Exception {
        PaymentRequest paymentRequest = new PaymentRequest();
        PaymentResponse paymentResponse = new PaymentResponse();

        when(externalServiceClient.callExternalService(paymentRequest)).thenReturn(paymentResponse);

        mockMvc.perform(MockMvcRequestBuilders.post("/processPayment")
               .contentType(MediaType.APPLICATION_JSON)
               .content("{\"amount\":100.0,\"currency\":\"USD\"}"))
               .andExpect(status().isOk());
    }
}