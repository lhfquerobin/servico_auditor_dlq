package com.luizquerobin.servicoauditor.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.luizquerobin.servicoauditor.domain.dto.OrderEventDTO;
import com.luizquerobin.servicoauditor.domain.dto.OrderItemDTO;
import com.luizquerobin.servicoauditor.domain.entity.AuditErrorEntity;
import com.luizquerobin.servicoauditor.domain.enums.AuditStatus;
import com.luizquerobin.servicoauditor.domain.enums.SeverityLevel;
import com.luizquerobin.servicoauditor.exception.ConsumerException;
import com.luizquerobin.servicoauditor.repository.AuditErrorRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuditService {

    private final ObjectMapper objectMapper;
    private final AuditErrorRepository repository;

    @Transactional
    public void process(OrderEventDTO event) {

        try {

            int totalItems = event.getOrderItems()
                    .stream()
                    .mapToInt(OrderItemDTO::getAmount)
                    .sum();

            SeverityLevel severity = calculateSeverity(totalItems);

            AuditErrorEntity entity = new AuditErrorEntity();

            entity.setErrorId(UUID.randomUUID());
            entity.setPayload(objectMapper.writeValueAsString(event));
            entity.setQueueName(event.getOrigin());
            entity.setTimestamp(event.getOccurredAt().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            entity.setStatus(AuditStatus.PENDING_ANALYSIS);
            entity.setSeverity(severity);

            repository.save(entity);
        } catch (Exception ex) {

            throw new ConsumerException("Erro ao processar mensagem da DLQ", ex);
        }
    }

    private SeverityLevel calculateSeverity(int totalItems) {

        if (totalItems > 100) {
            return SeverityLevel.HIGH;
        }

        if (totalItems >= 50) {
            return SeverityLevel.MEDIUM;
        }

        return SeverityLevel.LOW;
    }
}