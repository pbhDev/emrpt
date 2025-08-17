package com.patls.emrpt.repositories;

import com.patls.emrpt.dto.PatientDto;
import com.patls.emrpt.entities.Patient;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PatientSpecification {

    public static Specification<Patient> findByCriteria(String firstName, String lastName, LocalDate dob) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            // Add a predicate for firstName if it's provided
            if (firstName != null && !firstName.trim().isEmpty()) {
                predicates.add(criteriaBuilder.like(criteriaBuilder.lower(root.get("firstName")), "%" + firstName.toLowerCase() + "%"));
            }

            // Add a predicate for lastName if it's providedÍ
            if (lastName != null && !lastName.trim().isEmpty()) {
                predicates.add(criteriaBuilder.like(criteriaBuilder.lower(root.get("lastName")), "%" + lastName.toLowerCase() + "%"));
            }

            // Add a predicate for dateOfBirth if it's provided
            if (dob != null) {
                predicates.add(criteriaBuilder.equal(root.get("dateOfBirth"), dob));
            }

            // Combine all the predicates with an AND condition
            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}