package org.productionordersystem.controller;

import org.productionordersystem.Enum.PaymentStatus;
import org.productionordersystem.dto.request.PaymentRequest;
import org.productionordersystem.dto.response.PaymentResponse;
import org.productionordersystem.service.PaymentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payment")
public class PaymentController {
    private PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    public ResponseEntity<PaymentResponse> createPayment(@RequestBody PaymentRequest paymentRequest,
                                                         @RequestHeader("Idempotency-key") String idempotencyKey) {
        PaymentResponse payment = paymentService.createPayment(paymentRequest,idempotencyKey);
        return ResponseEntity.status(HttpStatus.CREATED).body(payment);
    }

}
