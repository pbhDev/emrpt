package com.patls.emrpt.services;

import com.patls.emrpt.dto.PatientDto;
import com.patls.emrpt.entities.Contact;
import com.patls.emrpt.entities.Patient;
import com.patls.emrpt.entities.Patient.Status;
import com.patls.emrpt.mappers.PatientMapper;
import com.patls.emrpt.repositories.ContactRepository;
import com.patls.emrpt.repositories.PatientRepository;
import com.patls.emrpt.repositories.PatientSpecification;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;
    private final PatientMapper patientMapper;
    private final ContactRepository contactRepo;

    @Override
    public PatientDto createPatient(PatientDto dto) {
//        Patient patient = patientMapper.toEntity(dto);
//        Patient saved = patientRepository.save(patient);
//        return patientMapper.toDto(saved);

        // 1. Map DTO → Entity
        Patient patient = patientMapper.toEntity(dto);

        // 2. Find or create the Contact for the physician
        Contact physician = contactRepo
                .findByJobTitleAndFirstNameAndLastName(
                        dto.getPhysicianJobTitle(),
                        dto.getPhysicianFirstName(),
                        dto.getPhysicianLastName()
                ).orElseGet(() -> {
                    // Not found → build, save, and return new Contact
                    Contact newPhys = Contact.builder()
                            .jobTitle(dto.getPhysicianJobTitle())
                            .firstName(dto.getPhysicianFirstName())
                            .lastName(dto.getPhysicianLastName())
                            // Other required fields can go here (or be null)
                            .contactType(Contact.ContactType.PHYSICIAN)
                            .fullName(dto.getPhysicianFirstName()
                                    + " " + dto.getPhysicianLastName())
                            .build();
                    return contactRepo.save(newPhys);
                });



        // 3. Save Entity
        patient.setPrimaryCarePhysician(physician);
        Patient saved = patientRepository.save(patient);

        // 4. Map Entity → DTO (including physician fields)
        return patientMapper.toDto(saved);
    }

// In /emrpt/src/main/java/com/patls/emrpt/services/PatientServiceImpl.java

    @Override
    public List<PatientDto> search(String name, String dob) {
        LocalDate dateOfBirth = null;

        // 1. Parse the date of birth string if it's provided and valid.
        if (dob != null && !dob.trim().isEmpty()) {
            try {
                dateOfBirth = LocalDate.parse(dob);
            } catch (DateTimeParseException e) {
                // It's good practice to log this for debugging, but we can safely
                // continue the search without the date filter.
                // log.warn("Invalid date format for DOB: {}", dob);
            }
        }

        // 2. Create the specification with whatever criteria we have.
        // This will work even if name or dateOfBirth is null.
        Specification<Patient> spec = PatientSpecification.findByCriteria(name, dateOfBirth);

        // 3. Execute the search with the specification.
        List<Patient> patients = patientRepository.findAll(spec);

        // 4. Map the results to DTOs.
        return patients.stream()
                .map(patientMapper::toDto)
                .collect(Collectors.toList());
    }

//    @Override
//    public List<PatientDto> search(String firstName, String lastName, String dob) {
//        LocalDate dateOfBirth = null;
//        if (dob != null && !dob.trim().isEmpty()) {
//            dateOfBirth = LocalDate.parse(dob);
//        }
//
//        // 1. Create the specification with the search criteria
//        Specification<Patient> spec = PatientSpecification.findByCriteria(firstName, lastName, dateOfBirth);
//
//        // 2. Call the repository's findAll method with the specification
//        List<Patient> patients = patientRepository.findAll(spec);
//
//        // 3. Map to DTOs as before
//        return patients.stream()
//                .map(patientMapper::toDto)
//                .collect(Collectors.toList());
//    }


//    @Override
//    public PatientDto updatePatient(UUID id, PatientDto dto) {
//        Patient existing = patientRepository.findById(id)
//                .orElseThrow(() -> new IllegalArgumentException("Patient not found: " + id));
//        Patient toUpdate = patientMapper.toEntity(dto);
//        toUpdate.setId(existing.getId());
//        Patient updated = patientRepository.save(toUpdate);
//        return patientMapper.toDto(updated);
//    }

    @Override
    public PatientDto updatePatient(UUID id, PatientDto dto) {
        Patient existing = patientRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Patient not found: " + id));

        // Map other fields
        patientMapper.updateEntity(dto, existing);


        // If physician fields have changed, lookup the new physician
        if (!dto.getPhysicianJobTitle().equals(existing.getPrimaryCarePhysician().getJobTitle())
                || !dto.getPhysicianFirstName().equals(existing.getPrimaryCarePhysician().getFirstName())
                || !dto.getPhysicianLastName().equals(existing.getPrimaryCarePhysician().getLastName())) {

            var physician = contactRepo.findByJobTitleAndFirstNameAndLastName(
                    dto.getPhysicianJobTitle(),
                    dto.getPhysicianFirstName(),
                    dto.getPhysicianLastName()
            ).orElseGet(() -> {
                // Not found → build, save, and return new Contact
                Contact newPhys = Contact.builder()
                        .jobTitle(dto.getPhysicianJobTitle())
                        .firstName(dto.getPhysicianFirstName())
                        .lastName(dto.getPhysicianLastName())
                        // Other required fields can go here (or be null)
                        .contactType(Contact.ContactType.PHYSICIAN)
                        .fullName(dto.getPhysicianFirstName()
                                + " " + dto.getPhysicianLastName())
                        .build();
                return contactRepo.save(newPhys);
            });
            existing.setPrimaryCarePhysician(physician);
        }

        Patient updated = patientRepository.save(existing);
        return patientMapper.toDto(updated);
    }

    @Override
    public void deletePatient(UUID id) {
        patientRepository.deleteById(id);
    }

    @Override
    public PatientDto getPatientById(UUID id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Patient not found: " + id));
        return patientMapper.toDto(patient);
    }

    @Override
    public Page<PatientDto> getAllPatients(Pageable pageable) {
        return patientRepository.findAll(pageable)
                .map(patientMapper::toDto);
    }

    @Override
    public Page<PatientDto> getPatientsByStatus(Status status, Pageable pageable) {
        return patientRepository.findByStatus(status, pageable)
                .map(patientMapper::toDto);
    }

    @Override
    public Page<PatientDto> getPatientsByCity(String city, Pageable pageable) {
        return patientRepository.findByCity(city, pageable)
                .map(patientMapper::toDto);
    }
}

