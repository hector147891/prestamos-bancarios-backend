package org.plan.halcon.security.service.securityservice.model.dao;

import org.plan.halcon.security.service.securityservice.model.entity.Loan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LoanRepository extends JpaRepository<Loan, Long> {
    List<Loan> findByUserId(Long userId);
}