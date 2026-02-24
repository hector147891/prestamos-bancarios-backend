package org.plan.halcon.security.service.securityservice.model.entity;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.*;

@Entity
@Table(name = "loans")
@Getter
@Setter
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double amount;

    private Integer termMonths;

    @Enumerated(EnumType.STRING)
    private LoanStatus status;

    private Long userId;
}