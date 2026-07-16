package com.example.inventory.stock;

import lombok.Data;

@Data
public class StockReserveDto {
    private String itemName;
    private long qty;
}
