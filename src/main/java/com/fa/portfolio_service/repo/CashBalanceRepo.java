package com.fa.portfolio_service.repo;

import com.fa.portfolio_service.entity.CashBalance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CashBalanceRepo  extends JpaRepository<CashBalance,String> {
}
