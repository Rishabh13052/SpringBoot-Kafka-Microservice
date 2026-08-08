package com.demokafka.order_service.controller;

import com.demokafka.base_domain.dto.Order;
import com.demokafka.base_domain.dto.OrderEvent;
import com.demokafka.order_service.kafka.OrderProducer;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class OrderController {
    private OrderProducer orderProducer;

    public OrderController(OrderProducer orderProducer) {
        this.orderProducer = orderProducer;
    }
    @PostMapping("/order")
    public String placeOrder(@RequestBody Order order){
        order.setId(UUID.randomUUID().toString());
        OrderEvent orderEvent = new OrderEvent();
        orderEvent.setOrder(order);
        orderEvent.setMsg("PENDING ORDER");
        orderEvent.setStatus("PENDING");

        orderProducer.sendMessage(orderEvent);
        return "Order Placed";
    }
}
