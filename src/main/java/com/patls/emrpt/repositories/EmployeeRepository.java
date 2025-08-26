package com.patls.emrpt.repositories;


import com.patls.emrpt.entities.Employee;
import com.patls.emrpt.entities.Patient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, UUID>, JpaSpecificationExecutor<Employee> {


    /**
     * Find an employee by their unique username.
     */
    Optional<Employee> findByUsername(String username);

    /**
     * Check if a username is already taken.
     */
    boolean existsByUsername(String username);

    /**
     * Find all active employees.
     */
    Page<Employee> findByIsActiveTrue(Pageable pageable);

//    @Override
//    Page<Employee> findAll(Pageable pageable);
}

