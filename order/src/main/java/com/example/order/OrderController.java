package com.example.order;

import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/order")
public class OrderController {

    private static final Logger logger = LoggerFactory.getLogger(OrderController.class);

    @PostMapping()
    public OrderDto createOrder() {
        OrderDto orderDto = new OrderDto();
        String id = UUID.randomUUID().toString();
        orderDto.setId(id);
        return orderDto;
    }

}
