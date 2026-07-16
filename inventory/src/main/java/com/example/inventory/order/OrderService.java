package com.example.inventory.order;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class OrderService {

    private RestClient restClient;

    public OrderService(@Value("${order.service.url}") String orderServiceUrl) {
        restClient = RestClient.create(orderServiceUrl);
    }

    public OrderRespDto createOrder() {
        OrderRespDto orderRespDto = restClient.post()
            .uri("/v1/order")
            .contentType(MediaType.APPLICATION_JSON)
            .retrieve()
            .body(OrderRespDto.class);
        return orderRespDto;
    }

}
