package com.banking.account.query.domain;


import com.banking.cqrs.core.domain.BaseEntity;
import lombok.*;

import javax.persistence.Entity;
import javax.persistence.Id;
import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Getter
@Setter
public class Incident extends BaseEntity {

    @Id
    private String id;
    private String empresa;
    private String sede;
    private Double latitud;
    private Double longitud;
    private String direccion;
    private Date fecha;
    private String motivo;
    private String estado;
    private String responsable;
}
