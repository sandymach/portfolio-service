package com.fa.portfolio_service.service;

import com.fa.portfolio_service.entity.CashBalance;
import com.fa.portfolio_service.entity.Portfolio;
import com.fa.portfolio_service.events.TradeEvent;
import com.fa.portfolio_service.events.portfolioWithold.PortfolioWithOld;
import com.fa.portfolio_service.repo.PortfolioRepo;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@Slf4j
public class PortfolioService {

    private final PortfolioRepo repo;
    private  final CashBalanceService cashBalanceService;

    public PortfolioService(PortfolioRepo repo,CashBalanceService cashBalanceService) {
        this.repo = repo;
        this.cashBalanceService = cashBalanceService;
    }

    @Transactional
    public PortfolioWithOld savePortfolio(TradeEvent event) {
        Portfolio portfolio = repo.findByClientIdAndSymbol(event.getClientId(), event.getSymbol())
                .orElseGet(() -> {
                    return Portfolio.builder().clientId(event.getClientId())
                            .quantity(0).symbol(event.getSymbol())
                            .avgPrice(BigDecimal.ZERO).build();
                });
        int oldQty = portfolio.getQuantity();
        BigDecimal oldAvg = portfolio.getAvgPrice();

        if ("BUY".equalsIgnoreCase(event.getSide())) {
            int newQty = portfolio.getQuantity() + event.getQuantity();

            BigDecimal newAvg = (portfolio.getAvgPrice().multiply(BigDecimal.valueOf(portfolio.getQuantity()))
                    .add(event.getPrice().multiply(BigDecimal.valueOf(event.getQuantity()))))
                    .divide(BigDecimal.valueOf(newQty), 2, BigDecimal.ROUND_HALF_UP);

            portfolio.setQuantity(newQty);
            portfolio.setAvgPrice(newAvg);
        } else if ("SELL".equalsIgnoreCase(event.getSide())) {
            if (portfolio.getQuantity() < event.getQuantity()) {
                throw new IllegalArgumentException("Insufficient shares to sell");
            }
            portfolio.setQuantity(portfolio.getQuantity() - event.getQuantity());
            // avgPrice remains same on sell - sell effects on profit or loss
        } else {
            throw new IllegalArgumentException("Side must be BUY or SELL");
        }

        portfolio.setLastUpdated(LocalDateTime.now());
        Portfolio portfolio_updated = repo.save(portfolio);
        CashBalance cashBalance = cashBalanceService.updateCashBalance(event);
        log.debug(portfolio_updated.toString());
        log.debug(cashBalance.toString());
        return new PortfolioWithOld(portfolio_updated,oldQty,oldAvg);
    }
}
