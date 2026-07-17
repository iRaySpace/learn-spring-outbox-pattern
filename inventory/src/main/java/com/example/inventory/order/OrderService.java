package com.example.inventory.order;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.example.inventory.order.exception.DuplicateEventException;

@Service
public class OrderService {

    private RestClient restClient;

    public OrderService(@Value("${order.service.url}") String orderServiceUrl) {
        restClient = RestClient.create(orderServiceUrl);
    }

    public OrderRespDto createOrder(String eventId) {
        OrderRespDto orderRespDto = restClient.post()
            .uri("/v1/order")
            .contentType(MediaType.APPLICATION_JSON)
            .header("X-Event-Id", eventId)
            .retrieve()
            .onStatus(s -> s.value() == 409, (req, resp) -> {
                throw new DuplicateEventException(eventId);
            })
            .body(OrderRespDto.class);
        return orderRespDto;
    }

}
