package com.langchain4j.service;

import com.langchain4j.model.OrderEntity;
import com.langchain4j.repositories.OrderRepository;
import org.springframework.stereotype.Service;

@Service
public class OrderService {


    private OrderRepository orderRepository;


    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;

    }

    public OrderEntity getOrderStatus(String orderId){

        return orderRepository.findByOrderId(orderId).
                orElseThrow(()->new RuntimeException("Order not found"));


    }

    public OrderEntity cancelOrder(String orderId){

        OrderEntity order=orderRepository.findByOrderId(orderId)
                .orElseThrow(()->new RuntimeException("Order not found"));

        if(order.getStatus().equalsIgnoreCase("Shipped")){
            throw new RuntimeException("Cannot cancel an order that has already been shipped");
        }
        order.setStatus("Cancelled");
        order.setExpectedDelivery(null);
        return orderRepository.save(order);


    }


}
