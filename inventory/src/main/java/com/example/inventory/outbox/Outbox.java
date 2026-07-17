package com.example.inventory.outbox;

import java.util.Date;

import org.springframework.data.annotation.Id;

import lombok.Data;

@Data
public class Outbox {

    @Id
    private String id;
    private String eventType;
    private Date createdAt;
    private Date publishedAt;
    private int attempts;

}
