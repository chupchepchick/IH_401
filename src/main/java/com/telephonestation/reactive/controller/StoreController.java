package com.telephonestation.reactive.controller;

import com.telephonestation.reactive.entity.*;
import com.telephonestation.reactive.service.StoreService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/store")
@RequiredArgsConstructor
public class StoreController {

    private final StoreService storeService;

    @GetMapping("/products")
    public Flux<Product> getProducts() {
        return storeService.getAllProducts();
    }

    @PostMapping("/products")
    public Mono<Product> addProduct(@RequestBody Product product) {
        return storeService.saveProduct(product);
    }

    @PostMapping("/orders")
    public Mono<Order> makeOrder(@RequestBody Order order) {
        return storeService.createAndPayOrder(order);
    }

    @PostMapping("/blacklist")
    public Mono<Blacklist> addToBlacklist(@RequestBody Blacklist blacklist) {
        return storeService.blockClient(blacklist);
    }
}