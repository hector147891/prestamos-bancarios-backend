package com.banking.account.query.api.dto;


import com.banking.account.common.dto.BaseResponse;
import com.banking.account.query.domain.BankAccount;
import com.banking.account.query.domain.Incident;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
public class IncidentLookupResponse extends BaseResponse {

    private List<Incident> incidents;
    public IncidentLookupResponse(String message){
        super(message);
    }
}
