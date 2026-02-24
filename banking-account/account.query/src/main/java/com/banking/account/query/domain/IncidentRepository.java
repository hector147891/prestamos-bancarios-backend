package com.banking.account.query.domain;

import com.banking.cqrs.core.domain.BaseEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface IncidentRepository extends CrudRepository<Incident, String> {
    List<BaseEntity> findAllByOrderByFechaDesc();
}
