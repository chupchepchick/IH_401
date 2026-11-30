package com.telephonestation.reactive.repository;

import com.telephonestation.reactive.entity.Order;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

public interface OrderRepository extends ReactiveCrudRepository<Order, Long> {
}