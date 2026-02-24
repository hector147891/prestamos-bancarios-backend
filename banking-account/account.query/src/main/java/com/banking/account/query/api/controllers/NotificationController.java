package com.banking.account.query.api.controllers;

import com.banking.account.query.api.dto.DeviceRegistrationRequest;
import com.banking.account.query.api.dto.DeviceToken;
import com.banking.account.query.domain.DeviceTokenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    @Autowired
    private DeviceTokenRepository deviceTokenRepository;

    @PostMapping("/register")
    public ResponseEntity<?> registerDevice(@RequestBody DeviceRegistrationRequest request) {
        // Guarda el token asociado al usuario en la base de datos.
        DeviceToken token = new DeviceToken(request.getUserId(), request.getDeviceToken());
        deviceTokenRepository.save(token);
        return ResponseEntity.ok("Token registrado exitosamente.");
    }
}
