package com.example.paymentservice.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@RestController
public class PaymentController {

    private final Random random = new Random();

    @Value("${server.port}")
    private String port;

    @GetMapping("/payments/{id}")
    public Map<String, Object> getPayment(@PathVariable("id") Long id) {
        Map<String, Object> resp = new HashMap<>();
        resp.put("paymentId", id);
        resp.put("paymentStatus", random.nextBoolean() ? "SUCCESS" : "FAILED");
        resp.put("servedByPort", port);
        return resp;
    }
}
