package com.telephonestation.reactive.service;

import com.telephonestation.reactive.entity.*;
import com.telephonestation.reactive.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class StoreService {

    private final ProductRepository productRepository;
    private final ClientRepository clientRepository;
    private final OrderRepository orderRepository;
    private final BlacklistRepository blacklistRepository;

    public Flux<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Mono<Product> saveProduct(Product product) {
        return productRepository.save(product);
    }

    public Mono<Order> createAndPayOrder(Order order) {
        return clientRepository.findById(order.getClientId())
                .switchIfEmpty(Mono.error(new RuntimeException("Клієнта не знайдено")))
                .flatMap(client -> {
                    if (client.isBlocked()) {
                        return Mono.error(new IllegalStateException("Відмовлено: клієнт у чорному списку"));
                    }
                    order.setCreatedAt(LocalDateTime.now());
                    order.setStatus("PAID");
                    return orderRepository.save(order);
                });
    }

    public Mono<Blacklist> blockClient(Blacklist entry) {
        return clientRepository.findById(entry.getClientId())
                .flatMap(client -> {
                    client.setBlocked(true);
                    return clientRepository.save(client);
                })
                .then(Mono.defer(() -> {
                    entry.setBlockedAt(LocalDateTime.now());
                    return blacklistRepository.save(entry);
                }));
    }
}