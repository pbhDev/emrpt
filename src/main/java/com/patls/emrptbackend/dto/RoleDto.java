package com.patls.emrptbackend.dto;

import lombok.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoleDto {
    private UUID id;
    private String name;         // Enum name, e.g. "ADMIN"
    private String description;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
