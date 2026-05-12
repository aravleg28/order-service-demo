package com.telstraacademy.orderservice.controller;

import com.telstraacademy.orderservice.dto.PaymentResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;


@RestController
@RequestMapping("/api/v1/orders")
public class OrderServiceController {

    private final RestTemplate restTemplate;

    public OrderServiceController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<String> placeOrder(@PathVariable String orderId) {

        String url = "http://localhost:8081/api/v1/payments/" + orderId;

        PaymentResponse payment = restTemplate.getForObject(url, PaymentResponse.class);

        if (payment!=null && "SUCCESS".equals(payment.getStatus())) {
            System.out.println("Response success");
            return ResponseEntity.ok("Order placed successfully for orderId = " + orderId);
        } else {
            System.out.println("Response Failure");
            return ResponseEntity.badRequest().body("Payment failed");
        }
    }

}
