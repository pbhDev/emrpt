package com.patls.emrptbackend.dto;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CptCodeDto {
    private UUID id;
    private String code;
    private String shortDescription;
    private boolean timeBased;
    private int units;
    private String category;
    private BigDecimal cost;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

