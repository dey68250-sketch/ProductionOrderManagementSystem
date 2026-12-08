package org.productionordersystem.dto.request;

import lombok.Getter;
import lombok.Setter;
import org.productionordersystem.Enum.PaymentMethod;

@Getter
@Setter
public class PaymentRequest {
    private Long orderId;
    private PaymentMethod paymentMethod;
}
