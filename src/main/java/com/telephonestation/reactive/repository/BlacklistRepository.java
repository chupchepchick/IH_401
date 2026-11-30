package com.telephonestation.reactive.repository;

import com.telephonestation.reactive.entity.Blacklist;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

public interface BlacklistRepository extends ReactiveCrudRepository<Blacklist, Long> {
}