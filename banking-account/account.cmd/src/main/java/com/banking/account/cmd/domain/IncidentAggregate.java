package com.banking.account.cmd.domain;

import com.banking.account.cmd.api.command.OpenIncidentCommand;
import com.banking.account.common.events.IncidentClosedEvent;
import com.banking.account.common.events.IncidentOpenedEvent;
import com.banking.account.common.events.IncidentStatusEvent;
import com.banking.cqrs.core.domain.AggregateRoot;
import lombok.NoArgsConstructor;
import java.util.Date;

@NoArgsConstructor
public class IncidentAggregate extends AggregateRoot {
    private Boolean estado;

    public IncidentAggregate(OpenIncidentCommand command){
        raiseEvent(IncidentOpenedEvent.builder()
                .id(command.getId())
                .empresa(command.getEmpresa())
                .sede(command.getSede())
                .latitud(command.getLatitud())
                .longitud(command.getLongitud())
                .direccion(command.getDireccion())
                .fecha(new Date())
                .motivo(command.getMotivo())
                .estado(command.getEstado())
                .responsable(command.getResponsable())
                .build());
    }

    public void apply(IncidentOpenedEvent event){
        this.id = event.getId();
        this.estado = true;
    }

    public void statusIncident() {
        if(!estado){
            throw new IllegalStateException("Sin estado");
        }

        raiseEvent(IncidentStatusEvent.builder()
                .id(this.id)
                .fecha(new Date())
                .build());
    }

    public void apply(IncidentStatusEvent event){
        this.id = event.getId();
    }


    public void closeIncident() {
        if(!estado){
            throw new IllegalStateException("La cuenta de banco esta cerrada");
        }

        raiseEvent(IncidentClosedEvent.builder()
                .id(this.id)
                .build());
    }

    public void apply(IncidentClosedEvent event){
        this.id = event.getId();
        this.estado = false;
    }
}
