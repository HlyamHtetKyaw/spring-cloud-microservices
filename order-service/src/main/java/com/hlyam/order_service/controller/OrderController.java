package com.hlyam.order_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;

@RestController
@RequestMapping("/order")
public class OrderController {
	@Autowired
    private WebClient.Builder webClientBuilder;
	
	@GetMapping
    public String placeOrder(@RequestParam String name) {
        Boolean isAvailable = webClientBuilder.build()
                .get()
                .uri("http://menu-service/menu/check?name=" + name)
                .retrieve()
                .bodyToMono(Boolean.class)
                .block();

        if (Boolean.TRUE.equals(isAvailable)) {
            return "Order Service: Success! " + name + " has been ordered.";
        } else {
            return "Order Service: Rejected. " + name + " is not on the menu.";
        }
    }
}
