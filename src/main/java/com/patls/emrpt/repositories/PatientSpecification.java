
package com.patls.emrpt.repositories;

import com.patls.emrpt.entities.Patient;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PatientSpecification {

    /**
     * Creates a Specification for searching patients based on a combined name field and date of birth.
     * The name field is split into terms, and the search looks for matches in both firstName and lastName.
     *
     * @param name A string containing one or more search terms for the patient's name.
     * @param dateOfBirth The exact date of birth to match.
     * @return A Specification for querying patients.
     */
    public static Specification<Patient> findByCriteria(String name, LocalDate dateOfBirth) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            // --- Name Predicate Logic ---
            if (StringUtils.hasText(name)) {
                // Split the name input by spaces to handle "John Doe", "Doe John", "John", etc.
                String[] nameTerms = name.trim().split("\\s+");

                // For each term, create an OR condition to check against firstName and lastName.
                // All terms must match (AND logic).
                for (String term : nameTerms) {
                    String likePattern = "%" + term.toLowerCase() + "%";
                    Predicate namePredicate = criteriaBuilder.or(
                            criteriaBuilder.like(criteriaBuilder.lower(root.get("firstName")), likePattern),
                            criteriaBuilder.like(criteriaBuilder.lower(root.get("lastName")), likePattern)
                    );
                    predicates.add(namePredicate);
                }
            }

            // --- Date of Birth Predicate Logic ---
            if (dateOfBirth != null) {
                predicates.add(criteriaBuilder.equal(root.get("dateOfBirth"), dateOfBirth));
            }

            // Combine all individual predicates with an AND condition.
            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}

//package com.patls.emrpt.repositories;
//
//import com.patls.emrpt.entities.Patient;
//import jakarta.persistence.criteria.Predicate;
//import org.springframework.data.jpa.domain.Specification;
//
//import java.util.ArrayList;
//import java.util.List;
//
//public class PatientSpecification {
//
//    public static Specification<Patient> findByCriteria(String firstName, String lastName) {
//        return (root, query, criteriaBuilder) -> {
//            List<Predicate> predicates = new ArrayList<>();
//
//            // Add a predicate for firstName if it's provided
//            if (firstName != null && !firstName.trim().isEmpty()) {
//                predicates.add(criteriaBuilder.like(criteriaBuilder.lower(root.get("firstName")), "%" + firstName.toLowerCase() + "%"));
//            }
//
//            // Add a predicate for lastName if it's providedÍ
//            if (lastName != null && !lastName.trim().isEmpty()) {
//                predicates.add(criteriaBuilder.like(criteriaBuilder.lower(root.get("lastName")), "%" + lastName.toLowerCase() + "%"));
//            }
//
//            // Add a predicate for dateOfBirth if it's provided
//            if (dob != null) {
//                predicates.add(criteriaBuilder.equal(root.get("dateOfBirth"), dob));
//            }
//
//            // Combine all the predicates with an AND condition
//            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
//        };
//    }
//}