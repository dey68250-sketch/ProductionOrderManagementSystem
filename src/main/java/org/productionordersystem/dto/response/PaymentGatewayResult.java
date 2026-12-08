package org.productionordersystem.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class PaymentGatewayResult {
    private boolean success;
    private boolean outcomeUnknown;
    private String message;
}
