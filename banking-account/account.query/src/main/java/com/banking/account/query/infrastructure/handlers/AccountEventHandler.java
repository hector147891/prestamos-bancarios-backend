package com.banking.account.query.infrastructure.handlers;

import com.banking.account.common.events.*;
import com.banking.account.query.domain.*;
import com.banking.account.query.service.FcmService;
import com.google.firebase.messaging.FirebaseMessagingException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class AccountEventHandler implements EventHandler{

    private static final Logger logger = LoggerFactory.getLogger(AccountEventHandler.class);

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private IncidentRepository incidentRepository;

    @Autowired
    private TransferRepository transferRepository;

    @Autowired
    private FcmService fcmService;

    @Override
    public void on(AccountOpenedEvent event) {
        var bankAccount = BankAccount.builder()
                .id(event.getId())
                .accountHolder(event.getAccountHolder())
                .creationDate(event.getCreatedDate())
                .accountType(event.getAccountType())
                .balance(event.getOpeningBalance())
                .build();

        accountRepository.save(bankAccount);
    }

    @Override
    public void on(FundsDepositedEvent event) {
        var bankAccount = accountRepository.findById(event.getId());
        if(bankAccount.isEmpty()){
            return;
        }

        var currentBalance = bankAccount.get().getBalance();
        var latestBalance = currentBalance + event.getAmount();
        bankAccount.get().setBalance(latestBalance);
        accountRepository.save(bankAccount.get());
    }

    @Override
    public void on(FundsWithdrawnEvent event) {
        var bankAccount = accountRepository.findById(event.getId());
        if(bankAccount.isEmpty()){
            return;
        }
        var currentBalance = bankAccount.get().getBalance();
        var latestBalance = currentBalance - event.getAmount();
        bankAccount.get().setBalance(latestBalance);
        accountRepository.save(bankAccount.get());
    }

    @Override
    public void on(AccountClosedEvent event) {

        accountRepository.deleteById(event.getId());
    }

    @Override
    public void on(TransferFundsEvent event) {
        TransferFunds transferFunds = TransferFunds.builder()
                .amount(event.getAmount())
                .debitAccount(event.getDebitAccount())
                .creditAccount(event.getCreditAccount())
                .sourceCurrency(event.getSourceCurrency())
                .targetCurrency(event.getTargetCurrency())
                .build();
        transferRepository.save(transferFunds);
    }

    @Override
    public void on(IncidentOpenedEvent event) {
        Incident incident = Incident.builder()
                .id(event.getId())
                .empresa(event.getEmpresa())
                .sede(event.getSede())
                .latitud(event.getLatitud())
                .longitud(event.getLongitud())
                .direccion(event.getDireccion())
                .fecha(new Date())
                .motivo(event.getMotivo())
                .estado(event.getEstado())
                .responsable(event.getResponsable())
                .build();
        incidentRepository.save(incident);

        try {
            fcmService.sendNotification("IncidentOpenedEvent","Nuevo incidente en "+event.getEmpresa()+"-"+event.getSede(),
                    "Motivo: "+event.getMotivo()+ "|"+"Estado: "+event.getEstado()+"|"+"Fecha: "+event.getFecha());
            logger.info("Mensaje enviado");
        } catch (FirebaseMessagingException e) {
            logger.error("Mensaje no enviado");
            throw new RuntimeException(e);
        }
    }


    @Override
    public void on(IncidentStatusEvent event) {
        Incident incident = Incident.builder()
                .id(event.getId())
                .empresa(event.getEmpresa())
                .sede(event.getSede())
                .latitud(event.getLatitud())
                .longitud(event.getLongitud())
                .direccion(event.getDireccion())
                .fecha(new Date())
                .motivo(event.getMotivo())
                .estado(event.getEstado())
                .responsable(event.getResponsable())
                .build();
        incidentRepository.save(incident);

        try {
            fcmService.sendNotification("IncidentOpenedEvent","Nuevo incidente en "+event.getEmpresa()+"-"+event.getSede(),
                    "Motivo: "+event.getMotivo()+ "|"+"Estado: "+event.getEstado()+"|"+"Fecha: "+event.getFecha());
            logger.info("Mensaje enviado");
        } catch (FirebaseMessagingException e) {
            logger.error("Mensaje no enviado");
            throw new RuntimeException(e);
        }
    }


    @Override
    public void on(NotificationEvent event) {

    }
}
