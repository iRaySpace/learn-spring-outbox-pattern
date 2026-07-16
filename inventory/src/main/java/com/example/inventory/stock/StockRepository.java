package com.example.inventory.stock;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface StockRepository extends MongoRepository<Stock, String>  {
    Optional<Stock> findByItemName(String itemName);
}
