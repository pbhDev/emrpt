package com.patls.emrptbackend.dto;

import lombok.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProgressNoteDto {
    private UUID id;
    private UUID patientId;
    private UUID employeeId;
    private UUID appointmentId;
    private UUID caseId;
    private String noteContent;
    private LocalDateTime noteDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
