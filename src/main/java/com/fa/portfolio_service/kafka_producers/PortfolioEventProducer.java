package com.fa.portfolio_service.kafka_producers;

import com.fa.portfolio_service.events.PortfolioAuditEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class PortfolioEventProducer {

    private final KafkaTemplate<String, PortfolioAuditEvent> kafkaTemplate;


    public PortfolioEventProducer(KafkaTemplate<String, PortfolioAuditEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishPortfolioAuditEvent(PortfolioAuditEvent auditEvent) {
        kafkaTemplate.send("portfolio-audit", auditEvent);
    }
}
