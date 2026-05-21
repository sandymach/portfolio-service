package com.fa.portfolio_service.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "cash_balance")
@Data
@Builder
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class CashBalance {

    @Id
    private String clientId;

    private BigDecimal availableCash;
    private String currency;
    private LocalDateTime lastUpdated;
}
