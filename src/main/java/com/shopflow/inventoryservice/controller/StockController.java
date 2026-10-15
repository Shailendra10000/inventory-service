package com.shopflow.inventoryservice.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

@RestController
public class StockController {

    private final AtomicReference<String> mode = new AtomicReference<>("normal");

    @GetMapping("/stock/{productId}")
    public ResponseEntity<Map<String, Object>> stock(@PathVariable int productId) throws InterruptedException {
        System.out.println("stock called for product " + productId + ", mode=" + mode.get());

        switch (mode.get()) {
            case "slow" -> Thread.sleep(5000);
            case "fail" -> { return ResponseEntity.status(503).build(); }
            case "flaky" -> { if (Math.random() < 0.5) return ResponseEntity.status(503).build(); }
            default -> { }
        }

        return ResponseEntity.ok(Map.of("productId", productId, "inStock", 10));

    }

    @PostMapping("/admin/mode/{value}")
    public String setMode(@PathVariable String value){
        mode.set(value);
        return "mode=" + value;

    }





}
