package org.productionordersystem.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderRequestItem {

    private Long productId;
    private Integer quantity;

}
