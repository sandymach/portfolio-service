package com.fa.portfolio_service.repo;

import com.fa.portfolio_service.entity.Portfolio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PortfolioRepo extends JpaRepository<Portfolio, Long> {

    List<Portfolio> findByClientId(String clientId);

    Optional<Portfolio> findByClientIdAndSymbol(String clientId, String symbol);
}
