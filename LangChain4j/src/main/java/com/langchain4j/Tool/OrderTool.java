package com.langchain4j.Tool;

import com.langchain4j.model.OrderEntity;
import com.langchain4j.service.OrderService;
import dev.langchain4j.agent.tool.Tool;
import org.springframework.stereotype.Service;

@Service
public class OrderTool {

    private OrderService orderService;

    public OrderTool(OrderService orderService){
        this.orderService=orderService;
    }

    @Tool("get the current status and delivery information for an order")
    public OrderEntity getOrderStatus(String orderId) {
        System.out.println("To Called ->getOrderStatus(" +orderId+ ")");
        return orderService.getOrderStatus(orderId);
    }

    @Tool("Cancelled Order")
    public OrderEntity cancelOrder(String orderId){
        System.out.println("To Called ->cancelOrder(" +orderId+ ")");
        return orderService.cancelOrder(orderId);
    }
}
