package org.productionordersystem.dto.response;

import lombok.Builder;
import lombok.Getter;
import org.productionordersystem.Enum.PaymentMethod;
import org.productionordersystem.Enum.PaymentStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Builder
public class PaymentResponse {
    private Long paymentId;
    private Long orderId;
    private BigDecimal amount;
    private PaymentMethod paymentMethod;
    private PaymentStatus paymentStatus;
    private String transactionId;
    private LocalDateTime paymentDate;
}
