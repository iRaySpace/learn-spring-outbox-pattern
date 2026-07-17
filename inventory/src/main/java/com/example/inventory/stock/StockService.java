package com.example.inventory.stock;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.inventory.order.OrderRespDto;
import com.example.inventory.order.OrderService;
import com.example.inventory.outbox.OutboxService;

@Service
public class StockService {
    
    private static final Logger logger = LoggerFactory.getLogger(StockService.class);

    @Autowired
    private StockRepository stockRepository;

    @Autowired
    private OutboxService outboxService;

    @Transactional
    public Optional<Stock> reserve(StockReserveDto stockReserveDto) {
        Optional<Stock> existingStock = stockRepository.findByItemName(stockReserveDto.getItemName());
        if (existingStock.isEmpty()) {
            return existingStock;
        }

        Stock stock = existingStock.get();
        stock.setQty(stock.getQty() - stockReserveDto.getQty());
        stockRepository.save(stock);
        outboxService.createOutbox("STOCK_RESERVED");

        return existingStock;
    }

}
