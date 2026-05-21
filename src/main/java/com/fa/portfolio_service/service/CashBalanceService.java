package com.fa.portfolio_service.service;

import com.fa.portfolio_service.entity.CashBalance;
import com.fa.portfolio_service.events.TradeEvent;
import com.fa.portfolio_service.repo.CashBalanceRepo;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class CashBalanceService {

    private final CashBalanceRepo cashBalanceRepository;


    public CashBalanceService(CashBalanceRepo cashBalanceRepository) {
        this.cashBalanceRepository = cashBalanceRepository;
    }


    public CashBalance updateCashBalance(TradeEvent event) {
        CashBalance cash = cashBalanceRepository.findById(event.getClientId())
                .orElseThrow(() -> new IllegalArgumentException("Cash account not found"));

        BigDecimal tradeAmount = event.getPrice().multiply(BigDecimal.valueOf(event.getQuantity()));

        if ("BUY".equalsIgnoreCase(event.getSide())) {
            cash.setAvailableCash(cash.getAvailableCash().subtract(tradeAmount));
        } else if ("SELL".equalsIgnoreCase(event.getSide())) {
            cash.setAvailableCash(cash.getAvailableCash().add(tradeAmount));
        }

        cash.setLastUpdated(LocalDateTime.now());
        return cashBalanceRepository.save(cash);
    }
}
