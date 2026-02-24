package com.banking.account.query.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.NotBlank;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeviceRegistrationRequest {

    @NotBlank(message = "El userId no puede estar vacío")
    private String userId;

    @NotBlank(message = "El deviceToken no puede estar vacío")
    private String deviceToken;
}
