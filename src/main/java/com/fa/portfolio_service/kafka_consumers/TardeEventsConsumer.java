package com.fa.portfolio_service.kafka_consumers;

import com.fa.portfolio_service.entity.Portfolio;
import com.fa.portfolio_service.events.PortfolioAuditEvent;
import com.fa.portfolio_service.events.TradeEvent;
import com.fa.portfolio_service.events.portfolioWithold.PortfolioWithOld;
import com.fa.portfolio_service.kafka_producers.PortfolioEventProducer;
import com.fa.portfolio_service.service.PortfolioService;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@Slf4j
public class TardeEventsConsumer {
    private PortfolioService service;
    private PortfolioEventProducer portfolioEventProducer;

    public TardeEventsConsumer(PortfolioService service, PortfolioEventProducer portfolioEventProducer) {
        this.service = service;
        this.portfolioEventProducer = portfolioEventProducer;
    }

    @KafkaListener(topics = "trade-executed", groupId = "portfolio-service-group-v1")
    @Transactional
    public void consumeTradeExecuted(TradeEvent event) {
        System.out.println("Received trade executed event: " + event);
        PortfolioWithOld portfolioWithOld = service.savePortfolio(event);

        PortfolioAuditEvent portfolioAuditEvent = PortfolioAuditEvent.builder().clientId(event.getClientId())
                .symbol(event.getSymbol())
                .oldQuantity(portfolioWithOld.oldQuantity())
                .newQuantity(portfolioWithOld.portfolio().getQuantity())
                .oldAvgPrice(portfolioWithOld.oldAverage())
                .newAvgPrice(portfolioWithOld.portfolio().getAvgPrice())
                .eventType(event.getSide())
                .eventTimestamp(LocalDateTime.now())
                .build();
        portfolioEventProducer.publishPortfolioAuditEvent(portfolioAuditEvent);

        log.debug(portfolioAuditEvent.toString());
    }
}
