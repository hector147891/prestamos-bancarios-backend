package com.banking.account.common.events;

import com.banking.cqrs.core.events.BaseEvent;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.Date;


@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class IncidentStatusEvent extends BaseEvent {
    private String empresa;
    private String sede;
    private Double latitud;
    private Double longitud;
    private String direccion;
    private Date fecha;
    private String motivo;
    private String estado;
    private String abiertoEvidencia;
    private String pendienteEvidencia;
    private String cerradoEvidencia;
    private String responsable;
}
