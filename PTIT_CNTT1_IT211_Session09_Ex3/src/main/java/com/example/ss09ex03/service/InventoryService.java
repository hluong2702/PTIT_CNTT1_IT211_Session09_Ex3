package com.example.ss09ex03.service;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class InventoryService {
    public void updateStock(String productId, int qty){
        log.info("Bat dau cap nhap kho cho san pham {} voi so luong {}", productId, qty);
    }
}
