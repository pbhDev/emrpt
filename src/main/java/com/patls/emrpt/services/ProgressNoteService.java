package com.patls.emrpt.services;


import com.patls.emrpt.dto.ProgressNoteDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface ProgressNoteService {
    ProgressNoteDto createProgressNote(ProgressNoteDto dto);
    ProgressNoteDto updateProgressNote(UUID id, ProgressNoteDto dto);
    void deleteProgressNote(UUID id);
    ProgressNoteDto getProgressNoteById(UUID id);
    Page<ProgressNoteDto> getAllProgressNotes(Pageable pageable);
    Page<ProgressNoteDto> getByPatient(UUID patientId, Pageable pageable);
    Page<ProgressNoteDto> getByEmployee(UUID employeeId, Pageable pageable);
    Page<ProgressNoteDto> getByCase(UUID caseId, Pageable pageable);
    Page<ProgressNoteDto> getByAppointment(UUID appointmentId, Pageable pageable);
}

