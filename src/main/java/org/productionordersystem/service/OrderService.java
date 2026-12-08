package org.productionordersystem.service;

import jakarta.transaction.Transactional;
import org.productionordersystem.Enum.OrderStatus;
import org.productionordersystem.dto.request.OrderRequest;
import org.productionordersystem.dto.request.OrderRequestItem;
import org.productionordersystem.dto.request.OrderStatusUpdate;
import org.productionordersystem.dto.response.OrderResponse;
import org.productionordersystem.entity.Order;
import org.productionordersystem.entity.OrderItem;
import org.productionordersystem.entity.Product;
import org.productionordersystem.exception.InsufficientStockException;
import org.productionordersystem.exception.ResourceNotFoundException;
import org.productionordersystem.repository.OrderRepository;
import org.productionordersystem.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService{
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    public OrderService(ProductRepository productRepository, OrderRepository orderRepository) {
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }

    public Product getProductById(long id){
        return productRepository.findByIdForUpdate(id).orElseThrow(() -> new ResourceNotFoundException("Product not found"));
    }

    @Transactional
    public OrderResponse createOrder(OrderRequest orderRequest){
        Order order = new Order();

        order.setCustomerName(orderRequest.getCustomerName());
        order.setStatus(OrderStatus.PENDING);
        order.setOrderDate(LocalDateTime.now());
        order.setTotalAmount(BigDecimal.ZERO);

        for(OrderRequestItem itemRequest : orderRequest.getItems()){
            Product product = getProductById(itemRequest.getProductId());

            if(product.getStockQuantity() < itemRequest.getQuantity()){
                throw new  InsufficientStockException(
                        "Insufficient stock for product: " + product.getName()
                );
            }

            product.setStockQuantity(product.getStockQuantity()-itemRequest.getQuantity());

            // Calculate item subtotal
            BigDecimal itemTotal = product.getPrice()
                    .multiply(BigDecimal.valueOf(itemRequest.getQuantity()));

            order.setTotalAmount(
                    order.getTotalAmount().add(itemTotal)
            );

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(product);
            orderItem.setQuantity(itemRequest.getQuantity());
            orderItem.setPrice(product.getPrice());

            order.getOrderItems().add(orderItem);
        }

        Order savedOrder = orderRepository.save(order);

        return OrderResponse.builder()
                .orderId(savedOrder.getId())
                .customerName(savedOrder.getCustomerName())
                .totalAmount(savedOrder.getTotalAmount())
                .orderStatus(savedOrder.getStatus())
                .orderDate(savedOrder.getOrderDate())
                .build();
    }

    public List<OrderResponse> getAllOrders(){
        List<Order> orders = orderRepository.findAll();

        return orders.stream()
                .map(order -> OrderResponse.builder()
                        .orderId(order.getId())
                        .customerName(order.getCustomerName())
                        .totalAmount(order.getTotalAmount())
                        .orderStatus(order.getStatus())
                        .orderDate(order.getOrderDate())
                        .build())
                .toList();
    }

    public OrderResponse getOrderById(long id){
        Order order = orderRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Order not found"));

        return OrderResponse.builder()
                .orderId(order.getId())
                .customerName(order.getCustomerName())
                .totalAmount(order.getTotalAmount())
                .orderStatus(order.getStatus())
                .orderDate(order.getOrderDate())
                .build();
    }

    public OrderResponse updateOrderStatus(Long id, OrderStatusUpdate orderStatus){
        Order order = orderRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Order not found"));

        order.setStatus(orderStatus.getStatus());

        Order updatedOrder = orderRepository.save(order);

        return OrderResponse.builder()
                .orderId(updatedOrder.getId())
                .customerName(updatedOrder.getCustomerName())
                .totalAmount(updatedOrder.getTotalAmount())
                .orderStatus(updatedOrder.getStatus())
                .orderDate(updatedOrder.getOrderDate())
                .build();
    }



    @Transactional
    public OrderResponse cancelOrderStatus(Long id) {

        Order order = orderRepository.findByIdForUpdate(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Order not found")
                );

        if (order.getStatus() != OrderStatus.PENDING) {
            throw new IllegalStateException(
                    "Only PENDING orders can be cancelled"
            );
        }

        for (OrderItem orderItem : order.getOrderItems()) {

            Product product = orderItem.getProduct();

            product.setStockQuantity(
                    product.getStockQuantity() + orderItem.getQuantity()
            );

            productRepository.save(product);
        }

        order.setStatus(OrderStatus.CANCELLED);

        Order updatedOrder = orderRepository.save(order);

        return OrderResponse.builder()
                .orderId(updatedOrder.getId())
                .customerName(updatedOrder.getCustomerName())
                .totalAmount(updatedOrder.getTotalAmount())
                .orderStatus(updatedOrder.getStatus())
                .orderDate(updatedOrder.getOrderDate())
                .build();
    }

    @Transactional
    public void restoreOrderStock(Long orderId){
        Order order = orderRepository.findByIdForUpdate(orderId).orElseThrow(() -> new ResourceNotFoundException("Order not found"));
        if(order.getStatus() != OrderStatus.PENDING){
            throw new IllegalStateException(
                    "Stock can only be restored for PENDING orders"
            );
        }
        for(OrderItem orderItem : order.getOrderItems()) {
            Product product = orderItem.getProduct();

            product.setStockQuantity(product.getStockQuantity()+orderItem.getQuantity());

            productRepository.save(product);
        }
        order.setStatus(OrderStatus.CANCELLED);
        orderRepository.save(order);
    }

}
