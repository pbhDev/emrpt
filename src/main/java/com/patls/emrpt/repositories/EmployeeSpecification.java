package com.patls.emrpt.repositories;

import com.patls.emrpt.entities.Employee;
import com.patls.emrpt.entities.Role;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

public class EmployeeSpecification {

    /**
     * Creates a Specification for searching employees based on a combined name field and/or role name.
     * The name field is split into terms, and the search looks for matches in both firstName and lastName.
     *
     * @param name     A string containing one or more search terms for the employee's name.
     * @param roleName The exact name of the role to filter by (e.g., "ADMIN", "PHYSICAL_THERAPIST").
     * @return A Specification for querying employees.
     */
    public static Specification<Employee> findByCriteria(String name, String roleName) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            // --- Name Predicate Logic (identical to PatientSpecification) ---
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

            // --- Role Name Predicate Logic ---
//            if (StringUtils.hasText(roleName)) {
//                // To query by a field in a related entity, we must perform a JOIN.
//                Join<Employee, Role> roleJoin = root.join("role");
//                // Now we can build a predicate on the 'name' field of the 'Role' entity.
//                predicates.add(criteriaBuilder.equal(roleJoin.get("name"), roleName));
//            }

            // Combine all individual predicates with an AND condition.
            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}