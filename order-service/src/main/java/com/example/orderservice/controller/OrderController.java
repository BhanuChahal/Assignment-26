package com.example.orderservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@RestController
public class OrderController {

    @Autowired
    private RestTemplate restTemplate;

    @GetMapping("/orders/{id}")
    public Map<String, Object> getOrder(@PathVariable("id") Long id) {
        // sample order data
        Map<String, Object> order = new HashMap<>();
        order.put("orderId", id);
        order.put("productName", "Laptop");

        // call payment-service by name (service discovery + load balancing)
        String url = "http://payment-service/payments/" + id;
        Map paymentResp = restTemplate.getForObject(url, Map.class);
        order.put("paymentStatus", paymentResp.get("paymentStatus"));
        order.put("paymentServedBy", paymentResp.get("servedByPort"));
        return order;
    }
}
