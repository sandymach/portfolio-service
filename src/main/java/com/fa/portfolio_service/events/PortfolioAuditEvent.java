package com.fa.portfolio_service.events;


import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;


@Data
@Builder
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class PortfolioAuditEvent {


    private String clientId;
    private String symbol;

    private Integer oldQuantity;
    private Integer newQuantity;

    private BigDecimal oldAvgPrice;
    private BigDecimal newAvgPrice;

    private String eventType; // BUY / SELL

    private LocalDateTime eventTimestamp;
}
