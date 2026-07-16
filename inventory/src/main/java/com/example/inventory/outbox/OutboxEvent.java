package com.example.inventory.outbox;

import java.util.Date;

import lombok.Data;

@Data
public class OutboxEvent {
    private String eventId;
    private String eventType;
    private String payload;
    private Date createdAt;
    private Date publishedAt;
    private int attempts;
}
