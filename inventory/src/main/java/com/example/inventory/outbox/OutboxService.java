package com.example.inventory.outbox;

import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.example.inventory.order.OrderRespDto;
import com.example.inventory.order.OrderService;
import com.example.inventory.order.exception.DuplicateEventException;

@Service
public class OutboxService {
    
    private static final Logger logger = LoggerFactory.getLogger(OutboxService.class);
    private static final int MAX_ATTEMPTS = 5;

    @Autowired
    private OutboxRepository outboxRepository;

    @Autowired
    private OrderService orderService;

    public Outbox createOutbox(String eventType) {
        logger.info("createOutbox()");
        Outbox outbox = new Outbox();
        outbox.setEventType(eventType);
        outbox.setCreatedAt(new Date());
        outbox.setAttempts(0);
        return outboxRepository.save(outbox);
    }

    @Scheduled(fixedDelay = 5000)
    public void relay() {
        Pageable pageable = PageRequest.of(0, 50);
        Page<Outbox> outboxPage = outboxRepository.findByPublishedAtIsNullAndAttemptsLessThan(MAX_ATTEMPTS, pageable);
        for (Outbox outbox : outboxPage.getContent()) {
            outbox.setAttempts(outbox.getAttempts() + 1);
            switch (outbox.getEventType()) {
                case "STOCK_RESERVED" -> handleStockReserved(outbox);
                default -> {
                    outbox.setAttempts(MAX_ATTEMPTS);
                    logger.error("relay(): Unknown eventType {}", outbox.getEventType());
                    continue;
                }
            }
            outboxRepository.save(outbox);
        }
    }

    private void handleStockReserved(Outbox outbox) {
        try {
            orderService.createOrder(outbox.getId());
            outbox.setPublishedAt(new Date());
        } catch (DuplicateEventException ex) {
            outbox.setPublishedAt(new Date());
            logger.warn("handleStockReserved(): {}", ex.getMessage());
        } catch (Exception ex) {
            logger.warn("handleStockReserved(): {}", ex.getMessage());
        }
    }

}
