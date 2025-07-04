package com.patls.emrptbackend.repositories;

import com.patls.emrptbackend.entities.Role;
import com.patls.emrptbackend.entities.Role.RoleName;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface RoleRepository extends JpaRepository<Role, UUID> {

    /**
     * Find a role by its enum name.
     */
    Optional<Role> findByName(RoleName name);

    /**
     * Check if a role with the given enum name already exists.
     */
    boolean existsByName(RoleName name);

    /**
     * Retrieve all roles with pagination support.
     */
    @Override
    Page<Role> findAll(Pageable pageable);
}
