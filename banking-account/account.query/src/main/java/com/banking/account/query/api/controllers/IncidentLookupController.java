package com.banking.account.query.api.controllers;


import com.banking.account.query.api.dto.IncidentLookupResponse;
import com.banking.account.query.api.queries.FindAllIncidentsOrderedByFechaDesc;
import com.banking.account.query.domain.Incident;
import com.banking.cqrs.core.infrastructure.QueryDispatcher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.MessageFormat;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

@RestController
@RequestMapping(path = "/query/api/v1/incidentLookup")
public class IncidentLookupController {

    private final Logger logger = Logger.getLogger(IncidentLookupController.class.getName());

    @Autowired
    private QueryDispatcher queryDispatcher;

    @GetMapping(path = "/")
    public ResponseEntity<IncidentLookupResponse> getAllAccounts(){
        try{
            List<Incident> incidents = queryDispatcher.send(new FindAllIncidentsOrderedByFechaDesc());
            if(incidents == null || incidents.size() == 0){
                return new ResponseEntity<>(null, HttpStatus.NO_CONTENT);
            }
            var response = IncidentLookupResponse.builder()
                    .incidents(incidents)
                    .message(MessageFormat.format("Se realizo la consulta con exito", null))
                    .build();

            return new ResponseEntity<>(response, HttpStatus.OK);

        }catch(Exception e){
            var safeErrorMessage = "Errores ejecutando la consulta";
            logger.log(Level.SEVERE, safeErrorMessage, e);
            return new ResponseEntity<>(new IncidentLookupResponse(safeErrorMessage), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
