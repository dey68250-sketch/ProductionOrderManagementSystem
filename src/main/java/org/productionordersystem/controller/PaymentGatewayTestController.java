
package org.productionordersystem.controller;

import org.productionordersystem.dto.response.PaymentGatewayResult;
import org.productionordersystem.service.PaymentGatewayService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test/payment-gateway")
public class PaymentGatewayTestController {

    private final PaymentGatewayService paymentGatewayService;

    public PaymentGatewayTestController(
            PaymentGatewayService paymentGatewayService) {
        this.paymentGatewayService = paymentGatewayService;
    }

    @GetMapping
    public ResponseEntity<PaymentGatewayResult> testPaymentGateway() {

        PaymentGatewayResult response =
                paymentGatewayService.processPayment();

        return ResponseEntity.ok(response);
    }
}
