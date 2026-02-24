package com.banking.account.query.domain;

import com.banking.account.query.api.dto.DeviceToken;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface DeviceTokenRepository extends CrudRepository<DeviceToken, Long> {

    // Devuelve todos los DeviceToken asociados a un userId concreto
    List<DeviceToken> findByUserId(String userId);

    // Devuelve un DeviceToken buscando por el token
    Optional<DeviceToken> findByDeviceToken(String deviceToken);

    // Ejemplo de método que busque por un campo booleano, si tu DeviceToken lo tuviera
    List<DeviceToken> findByActiveTrue();
}
