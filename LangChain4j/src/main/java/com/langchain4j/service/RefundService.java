package com.langchain4j.service;

import com.langchain4j.model.OrderEntity;
import com.langchain4j.model.RefundPolicy;
import com.langchain4j.repositories.OrderRepository;
import com.langchain4j.repositories.RefundPolicyRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RefundService {

    private RefundPolicyRepository repository;
    private OrderRepository orderRepository;
    public RefundService(RefundPolicyRepository repository, OrderRepository orderRepository) {
        this.repository = repository;
        this.orderRepository = orderRepository;
    }

    public RefundPolicy checkEligibility(String orderSatus){
        System.out.println("Refund Service-->Checking Status :" +orderSatus);
        return repository.findByOrderStatus(orderSatus).orElseThrow(
                ()->new RuntimeException("Refund Policy Not Found For This" +orderSatus));

    }

    @Transactional
    public String processRefund(String orderId) {

        OrderEntity order = orderRepository.findByOrderId(orderId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Order not found: " + orderId
                        )
                );

        if ("REFUNDED".equalsIgnoreCase(order.getPaymentStatus())) {
            return "Refund already completed for " + orderId;
        }

        order.setPaymentStatus("REFUNDED");
        order.setStatus("CANCELLED");
        order.setExpectedDelivery(null);

        orderRepository.save(order);

        System.out.println(
                "REFUND COMPLETED -> " + orderId
        );

        return """
                Refund completed successfully.
                Order ID: %s
                Amount: %s
                Payment Status: %s
                Order Status: %s
                """
                .formatted(
                        order.getOrderId(),
                        order.getTotalAmount(),
                        order.getPaymentStatus(),
                        order.getStatus()
                );
    }

}
