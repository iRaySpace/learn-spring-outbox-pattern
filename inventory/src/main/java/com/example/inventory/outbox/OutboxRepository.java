package com.example.inventory.outbox;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface OutboxRepository extends MongoRepository<Outbox, String> {
    public Page<Outbox> findByPublishedAtIsNullAndAttemptsLessThan(int maxAttempts, Pageable pageable);
}
