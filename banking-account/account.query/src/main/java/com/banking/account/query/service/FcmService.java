package com.banking.account.query.service;

import com.google.firebase.messaging.*;
import org.springframework.stereotype.Service;

@Service
public class FcmService {

    public String sendNotification(String topic, String title, String body) throws FirebaseMessagingException {
        // Construir la notificación utilizando el método builder() (constructor privado)
        Notification notification = Notification.builder()
                .setTitle(title)
                .setBody(body)
                .build();

        // Construir el mensaje asignándole el token del dispositivo y la notificación creada
        Message message = Message.builder()
                .setTopic(topic)
                .setNotification(notification)
                .build();

        // Enviar el mensaje a través de FirebaseMessaging y devolver el ID del mensaje
        return FirebaseMessaging.getInstance().send(message);
    }
}
