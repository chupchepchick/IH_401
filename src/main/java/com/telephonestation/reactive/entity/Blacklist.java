package com.telephonestation.reactive.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Table("blacklist")
public class Blacklist {
    @Id
    private Long id;
    private Long clientId;
    private Long administratorId;
    private String reason;
    private LocalDateTime blockedAt;
}