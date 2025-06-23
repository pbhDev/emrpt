package com.patls.emrpt.services;

import com.patls.emrpt.dto.DocumentDto;
import com.patls.emrpt.entities.Document;
import com.patls.emrpt.entities.Document.DocumentType;
import com.patls.emrpt.mappers.DocumentMapper;
import com.patls.emrpt.repositories.DocumentRepository;
import com.patls.emrpt.services.DocumentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DocumentServiceImpl implements DocumentService {

    private final DocumentRepository repository;
    private final DocumentMapper mapper;

    @Override
    public DocumentDto createDocument(DocumentDto dto) {
        Document doc = mapper.toEntity(dto);
        Document saved = repository.save(doc);
        return mapper.toDto(saved);
    }

    @Override
    public DocumentDto updateDocument(UUID id, DocumentDto dto) {
        Document existing = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Document not found: " + id));
        Document toUpdate = mapper.toEntity(dto);
        toUpdate.setId(existing.getId());
        Document updated = repository.save(toUpdate);
        return mapper.toDto(updated);
    }

    @Override
    public void deleteDocument(UUID id) {
        repository.deleteById(id);
    }

    @Override
    public DocumentDto getDocumentById(UUID id) {
        Document doc = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Document not found: " + id));
        return mapper.toDto(doc);
    }

    @Override
    public Page<DocumentDto> getAllDocuments(Pageable pageable) {
        return repository.findAll(pageable).map(mapper::toDto);
    }

    @Override
    public Page<DocumentDto> getByPatient(UUID patientId, Pageable pageable) {
        return repository.findByPatientId(patientId, pageable).map(mapper::toDto);
    }

    @Override
    public Page<DocumentDto> getByUploader(UUID employeeId, Pageable pageable) {
        return repository.findByUploadedBy_Id(employeeId, pageable).map(mapper::toDto);
    }

    @Override
    public Page<DocumentDto> getByCase(UUID caseId, Pageable pageable) {
        return repository.findByCaseId(caseId, pageable).map(mapper::toDto);
    }

    @Override
    public Page<DocumentDto> getByAppointment(UUID appointmentId, Pageable pageable) {
        return repository.findByAppointmentId(appointmentId, pageable).map(mapper::toDto);
    }

    @Override
    public Page<DocumentDto> getByType(DocumentType type, Pageable pageable) {
        return repository.findByDocumentType(type, pageable).map(mapper::toDto);
    }
}

