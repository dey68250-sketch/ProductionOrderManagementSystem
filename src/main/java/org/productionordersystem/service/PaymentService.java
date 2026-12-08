package org.productionordersystem.service;

import jakarta.transaction.Transactional;
import org.productionordersystem.Enum.PaymentStatus;
import org.productionordersystem.dto.request.PaymentRequest;
import org.productionordersystem.dto.response.PaymentGatewayResult;
import org.productionordersystem.dto.response.PaymentResponse;
import org.productionordersystem.entity.Order;
import org.productionordersystem.entity.Payment;
import org.productionordersystem.exception.IdempotencyKeyConflictException;
import org.productionordersystem.exception.ResourceNotFoundException;
import org.productionordersystem.repository.OrderRepository;
import org.productionordersystem.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
public class PaymentService {
    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;
    private final PaymentGatewayService paymentGatewayService;
    private final OrderService orderService;

    public PaymentService(PaymentRepository paymentRepository, OrderRepository orderRepository, PaymentGatewayService paymentGatewayService, OrderService orderService) {
        this.paymentRepository = paymentRepository;
        this.orderRepository = orderRepository;
        this.paymentGatewayService = paymentGatewayService;
        this.orderService = orderService;
    }

    public Order getOrderById(Long orderId){
        Order order = orderRepository.findById(orderId).orElseThrow(()-> new ResourceNotFoundException("Order not found"));
        return order;
    }

    @Transactional
    public PaymentResponse createPayment(PaymentRequest paymentRequest, String idempotencyKey){
        Optional<Payment> paymentIdempotency = paymentRepository.findByIdempotencyKey(idempotencyKey);

        if(paymentIdempotency.isPresent()){
            Payment existingPayment = paymentIdempotency.get();
            if(!existingPayment.getOrder().getId().equals(paymentRequest.getOrderId())){
                throw new IdempotencyKeyConflictException("Idemotency Key already exists for another Order");
            }
            return mapToResponse(existingPayment);
        }

        Order order = getOrderById(paymentRequest.getOrderId());

        Payment payment = new Payment();

        payment.setOrder(order);
        payment.setAmount(order.getTotalAmount());
        payment.setPaymentMethod(paymentRequest.getPaymentMethod());
        payment.setPaymentStatus(PaymentStatus.PENDING);
        payment.setTransactionId(UUID.randomUUID().toString());
        payment.setPaymentDate(LocalDateTime.now());
        payment.setIdempotencyKey(idempotencyKey);

        Payment savedPayment = paymentRepository.save(payment);

        savedPayment.setPaymentStatus(PaymentStatus.PROCESSING);

        Payment payment1 = paymentRepository.save(savedPayment);

        PaymentGatewayResult gatewayResult = paymentGatewayService.processPayment();

        if(gatewayResult.isSuccess()){
            payment1.setPaymentStatus(PaymentStatus.SUCCESS);
        } else if (gatewayResult.isOutcomeUnknown()) {
            payment1.setPaymentStatus(PaymentStatus.PROCESSING);
        } else{
            payment1.setPaymentStatus(PaymentStatus.FAILED);
            orderService.restoreOrderStock(payment1.getOrder().getId());
        }

        Payment savedPayment1 = paymentRepository.save(payment1);

        return mapToResponse(savedPayment1);
    }

    private PaymentResponse mapToResponse(Payment payment){
        return PaymentResponse.builder()
                .paymentId(payment.getId())
                .orderId(payment.getOrder().getId())
                .amount(payment.getAmount())
                .paymentMethod(payment.getPaymentMethod())
                .paymentStatus(payment.getPaymentStatus())
                .transactionId(payment.getTransactionId())
                .paymentDate(payment.getPaymentDate())
                .build();

    }
}
