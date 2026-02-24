package org.plan.halcon.security.service.securityservice.controller;

import lombok.RequiredArgsConstructor;
import org.plan.halcon.security.service.securityservice.model.entity.Loan;
import org.plan.halcon.security.service.securityservice.model.service.LoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/loans")
@RequiredArgsConstructor
public class LoanController {

    @Autowired
    private  LoanService service;

    @PostMapping
    public ResponseEntity<?> requestLoan(
            @Valid @RequestBody Loan loan,
             Long userId) {


        return ResponseEntity.ok(
                service.requestLoan(loan, userId)
        );
    }

    @GetMapping("/my")
    public ResponseEntity<?> myLoans(
             Long  userId) {


        return ResponseEntity.ok(
                service.findByUser(userId)
        );
    }

    @PutMapping("/admin/{id}/approve")
    @PreAuthorize("hasRole('SUPERADMIN')")
    public ResponseEntity<?> approve(@PathVariable Long id) {
        return ResponseEntity.ok(service.approve(id));
    }

    @PutMapping("/admin/{id}/reject")
    @PreAuthorize("hasRole('SUPERADMIN')")
    public ResponseEntity<?> reject(@PathVariable Long id) {
        return ResponseEntity.ok(service.reject(id));
    }
}