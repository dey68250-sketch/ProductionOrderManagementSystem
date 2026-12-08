package org.productionordersystem.service;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.productionordersystem.dto.response.PaymentGatewayResult;
import org.springframework.stereotype.Service;

@Service
public class PaymentGatewayService {

    @CircuitBreaker(name = "rupay", fallbackMethod = "paymentFallback")
    public PaymentGatewayResult processPayment() {

        System.out.println("Calling Rupay gateway...");

        if (Math.random() < 0.7) {
            throw new RuntimeException("Rupay server is unavailable");
        }

        return new PaymentGatewayResult(
                true,
                false,
                "Payment Processed successfully"
        );
    }

    public PaymentGatewayResult paymentFallback(Throwable throwable) {

        System.out.println("Circuit Breaker fallback executed!");

        return new PaymentGatewayResult(
                false,
                true,
                "Payment gateway is temporarily unavailable. Outcome unknown."
        );
    }
}