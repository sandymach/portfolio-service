package com.fa.portfolio_service.events;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
@Setter
@Getter
public class TradeEvent {
    private String orderId;
    private String advisorId;
    private String clientId;
    private String symbol;
    private String side;
    private int quantity;
    private BigDecimal price;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
