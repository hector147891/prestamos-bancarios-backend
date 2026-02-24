package com.banking.account.cmd.api.command;

import com.banking.cqrs.core.commands.BaseCommand;
import lombok.Data;

import java.util.Date;

@Data
public class StatusIncidentCommand extends BaseCommand {
    private String empresa;
    private String sede;
    private Double latitud;
    private Double longitud;
    private String direccion;
    private Date fecha;
    private Date fechaAbierto;
    private Date fechaPendiente;
    private Date fechaCerrado;
    private String motivo;
    private String estado;
    private String abiertoEvidencia;
    private String pendienteEvidencia;
    private String cerradoEvidencia;
    private String responsable;
}
