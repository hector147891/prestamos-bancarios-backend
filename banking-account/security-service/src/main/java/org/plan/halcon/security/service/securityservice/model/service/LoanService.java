package org.plan.halcon.security.service.securityservice.model.service;

import lombok.RequiredArgsConstructor;
import org.plan.halcon.security.service.securityservice.model.dao.LoanRepository;
import org.plan.halcon.security.service.securityservice.model.entity.Loan;
import org.plan.halcon.security.service.securityservice.model.entity.LoanStatus;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LoanService {

    private final LoanRepository repository;

    @Transactional
    public Loan requestLoan(Loan loan, Long userId) {
        loan.setStatus(LoanStatus.PENDING);
        loan.setUserId(userId);
        return repository.save(loan);
    }

    @Transactional
    @CacheEvict(value = "loans", key = "#id")
    public Loan approve(Long id) {

        Loan loan = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Loan not found"));

        loan.setStatus(LoanStatus.APPROVED);
        return repository.save(loan);
    }

    @Transactional
    @CacheEvict(value = "loans", key = "#id")
    public Loan reject(Long id) {

        Loan loan = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Loan not found"));

        loan.setStatus(LoanStatus.REJECTED);
        return repository.save(loan);
    }

    @Cacheable("loans")
    public List<Loan> findByUser(Long userId) {
        return repository.findByUserId(userId);
    }
}