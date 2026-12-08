package org.productionordersystem.controller;

import lombok.Getter;
import org.productionordersystem.dto.request.OrderRequest;
import org.productionordersystem.dto.request.OrderStatusUpdate;
import org.productionordersystem.dto.response.OrderResponse;
import org.productionordersystem.service.OrderService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public ResponseEntity<List<OrderResponse>> getAllOrders() {

        List<OrderResponse> orders = orderService.getAllOrders();

        return ResponseEntity.status(HttpStatus.OK).body(orders);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponse> getOrderById(@PathVariable Long id) {
        OrderResponse product = orderService.getOrderById(id);
        return ResponseEntity.status(HttpStatus.OK).body(product);
    }


    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(
            @RequestBody OrderRequest request) {

        OrderResponse response = orderService.createOrder(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PutMapping("/{id}/update")
    public ResponseEntity<OrderResponse> updateOrderStatus(@PathVariable Long id, @RequestBody OrderStatusUpdate orderStatus){
        OrderResponse response = orderService.updateOrderStatus(id, orderStatus);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PutMapping("/{id}/cancel")
    public ResponseEntity<OrderResponse> cancelOrder(@PathVariable Long id){
        OrderResponse response = orderService.cancelOrderStatus(id);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }


}