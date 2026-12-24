package com.example.pharmacy_service.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/bill")
@RefreshScope
public class BillController {

    @Value("${pharmacy.vat-rate}")
    private double vatRate;

    @PostMapping
    public Map<String, Object> calculateBill(@RequestBody Map<String, Object> request) {
        double subTotal = Double.parseDouble(request.get("totalAmount").toString());
        double vatAmount = subTotal * (vatRate / 100.0);
        double finalTotal = subTotal + vatAmount;

        return Map.of(
                "subTotal", subTotal,
                "vatRatePercent", vatRate,
                "vatAmount", vatAmount,
                "finalTotal", finalTotal
        );
    }
}