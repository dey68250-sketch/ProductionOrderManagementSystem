package org.productionordersystem.dto.request;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class OrderRequest {
    private String customerName;
    private List<OrderRequestItem> items;
}
