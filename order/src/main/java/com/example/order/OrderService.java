package com.example.order;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private static final Logger logger = LoggerFactory.getLogger(OrderService.class);

    private List<String> processedEventIds = new ArrayList<>();

    public ResponseEntity<OrderDto> createOrder(String eventId) {
        if (eventId != null && processedEventIds.contains(eventId)) {
            logger.warn("createOrder(): Event {} already processed", eventId);
            return ResponseEntity.status(HttpStatus.CONFLICT.value()).build();
        }
        processedEventIds.add(eventId);
        OrderDto orderDto = new OrderDto(UUID.randomUUID().toString());
        return ResponseEntity.ok(orderDto);
    }

}
