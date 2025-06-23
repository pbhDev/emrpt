package com.patls.emrpt.services;

import com.patls.emrpt.dto.ProgressNoteDto;
import com.patls.emrpt.entities.ProgressNote;
import com.patls.emrpt.mappers.ProgressNoteMapper;
import com.patls.emrpt.repositories.ProgressNoteRepository;
import com.patls.emrpt.services.ProgressNoteService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProgressNoteServiceImpl implements ProgressNoteService {

    private final ProgressNoteRepository repo;
    private final ProgressNoteMapper mapper;

    @Override
    public ProgressNoteDto createProgressNote(ProgressNoteDto dto) {
        ProgressNote entity = mapper.toEntity(dto);
        ProgressNote saved = repo.save(entity);
        return mapper.toDto(saved);
    }

    @Override
    public ProgressNoteDto updateProgressNote(UUID id, ProgressNoteDto dto) {
        ProgressNote existing = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ProgressNote not found: " + id));
        ProgressNote toUpdate = mapper.toEntity(dto);
        toUpdate.setId(existing.getId());
        ProgressNote updated = repo.save(toUpdate);
        return mapper.toDto(updated);
    }

    @Override
    public void deleteProgressNote(UUID id) {
        repo.deleteById(id);
    }

    @Override
    public ProgressNoteDto getProgressNoteById(UUID id) {
        ProgressNote pn = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("ProgressNote not found: " + id));
        return mapper.toDto(pn);
    }

    @Override
    public Page<ProgressNoteDto> getAllProgressNotes(Pageable pageable) {
        return repo.findAll(pageable).map(mapper::toDto);
    }

    @Override
    public Page<ProgressNoteDto> getByPatient(UUID patientId, Pageable pageable) {
        return repo.findByPatientId(patientId, pageable).map(mapper::toDto);
    }

    @Override
    public Page<ProgressNoteDto> getByEmployee(UUID employeeId, Pageable pageable) {
        return repo.findByEmployee_Id(employeeId, pageable).map(mapper::toDto);
    }

    @Override
    public Page<ProgressNoteDto> getByCase(UUID caseId, Pageable pageable) {
        return repo.findByCaseId(caseId, pageable).map(mapper::toDto);
    }

    @Override
    public Page<ProgressNoteDto> getByAppointment(UUID appointmentId, Pageable pageable) {
        return repo.findByAppointmentId(appointmentId, pageable).map(mapper::toDto);
    }
}
