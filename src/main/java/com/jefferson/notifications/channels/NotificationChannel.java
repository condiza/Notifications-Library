package com.jefferson.notifications.channels;

import com.jefferson.notifications.core.NotificationRequest;
import com.jefferson.notifications.core.NotificationResponse;
import java.util.concurrent.CompletableFuture;


//Esta es la definicion de un "contrato" que todos los canales de notificacion

public interface NotificationChannel {

    //Envía una notificación de forma sincrónica.
    NotificationResponse send(NotificationRequest request);

    // ejecuta el envio asincrono del hilo separado usando CompletableFuture
    default CompletableFuture<NotificationResponse> sendAsync(NotificationRequest request) {
        return CompletableFuture.supplyAsync(() -> send(request));
    }
}
