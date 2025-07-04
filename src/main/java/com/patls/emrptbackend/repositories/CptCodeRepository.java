package com.patls.emrptbackend.repositories;

import com.patls.emrptbackend.entities.CptCode;
import com.patls.emrptbackend.entities.CptCode.CptCodeEnum;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface CptCodeRepository extends JpaRepository<CptCode, UUID> {
    Optional<CptCode> findByCode(CptCodeEnum code);
    Page<CptCode> findByCategory(String category, Pageable pageable);
}

