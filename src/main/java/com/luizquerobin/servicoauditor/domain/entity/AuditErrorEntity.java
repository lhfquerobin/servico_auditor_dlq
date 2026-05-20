package com.luizquerobin.servicoauditor.domain.entity;

import com.luizquerobin.servicoauditor.domain.enums.AuditStatus;
import com.luizquerobin.servicoauditor.domain.enums.SeverityLevel;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "audit_error")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AuditErrorEntity {

    @Id
    private UUID errorId;

    private String queueName;

    @Column(columnDefinition = "TEXT")
    private String payload;

    private String timestamp;

    @Enumerated(EnumType.STRING)
    private AuditStatus status;

    @Enumerated(EnumType.STRING)
    private SeverityLevel severity;
}