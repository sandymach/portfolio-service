package com.fa.portfolio_service.events.portfolioWithold;

import com.fa.portfolio_service.entity.Portfolio;

import java.math.BigDecimal;

public record PortfolioWithOld(Portfolio portfolio, int oldQuantity, BigDecimal oldAverage) {
}
