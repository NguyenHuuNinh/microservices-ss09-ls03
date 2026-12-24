package com.example.pharmacy_service.service;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WarehouseService {

    private final RestTemplate restTemplate = new RestTemplate();

    @CircuitBreaker(name = "warehouseCB", fallbackMethod = "checkStockFallback")
    public String checkStock(String drugCode) {
        String url = "http://localhost:8089/api/v1/warehouse/stock/" + drugCode;
        return restTemplate.getForObject(url, String.class);
    }

    // Hàm fallback trả về nhanh khi warehouse-service sập hoặc mạch đang OPEN
    public String checkStockFallback(String drugCode, Throwable ex) {
        return "Fallback: Kho tong dang bao tri hoac khong phan hoi. Tam thoi khong kiem tra duoc ton kho cho ma thuoc: "
                + drugCode + " (Ly do: " + ex.getClass().getSimpleName() + ")";
    }
}