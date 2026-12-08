package org.productionordersystem.dto.request;

import lombok.Getter;
import lombok.Setter;
import org.productionordersystem.Enum.OrderStatus;

@Getter
@Setter
public class OrderStatusUpdate {
    private OrderStatus status;
}
