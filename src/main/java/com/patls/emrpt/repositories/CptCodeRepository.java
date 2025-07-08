package com.patls.emrpt.repositories;

import com.patls.emrpt.entities.CptCode;
import com.patls.emrpt.entities.CptCode.CptCodeEnum;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface CptCodeRepository extends JpaRepository<CptCode, UUID> {
    Optional<CptCode> findByCode(CptCodeEnum code);
    Page<CptCode> findByCategory(String category, Pageable pageable);
}

