package com.luizquerobin.servicoauditor.consumer;

import com.luizquerobin.servicoauditor.service.AuditService;
import io.awspring.cloud.sqs.annotation.SqsListener;
import org.springframework.stereotype.Component;

@Component
public class DlqConsumer {

    private final AuditService auditService;

    public DlqConsumer(AuditService auditService) {
        this.auditService = auditService;
    }

    @SqsListener("${queue.dlq-name}")
    public void consume(String payload) {

        System.out.println("Mensagem recebida da DLQ");

        auditService.process(payload);

        System.out.println("Mensagem salva no banco.");
    }
}