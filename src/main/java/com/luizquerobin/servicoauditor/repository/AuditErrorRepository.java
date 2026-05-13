package com.luizquerobin.servicoauditor.repository;

import com.luizquerobin.servicoauditor.domain.entity.AuditErrorEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface AuditErrorRepository extends JpaRepository<AuditErrorEntity, UUID> {
}