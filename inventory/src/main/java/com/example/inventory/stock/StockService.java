package com.example.inventory.stock;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.example.inventory.order.OrderRespDto;
import com.example.inventory.order.OrderService;

@Service
public class StockService {
    
    private static final Logger logger = LoggerFactory.getLogger(StockService.class);

    @Autowired
    private StockRepository stockRepository;

    @Autowired
    private OrderService orderService;

    public Optional<Stock> reserve(StockReserveDto stockReserveDto) {
        Optional<Stock> existingStock = stockRepository.findByItemName(stockReserveDto.getItemName());
        if (existingStock.isEmpty()) {
            return existingStock;
        }

        Stock stock = existingStock.get();
        stock.setQty(stock.getQty() - stockReserveDto.getQty());
        stockRepository.save(stock);

        // Inform the order service
        createOrder();

        return existingStock;
    }

    private void createOrder() {
        CompletableFuture.runAsync(() -> {
            OrderRespDto order = orderService.createOrder();
            logger.info("orderService.createOrder(): {}", order);
        }).exceptionally(ex -> {
            logger.error("createOrder() failed: {}", ex.getMessage());
            return null;
        });
    }

}
