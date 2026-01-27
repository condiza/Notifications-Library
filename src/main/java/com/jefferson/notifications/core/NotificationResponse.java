package com.jefferson.notifications.core;

import lombok.Getter;
import lombok.ToString;

//define el "contrato" estándar de respuesta para el envío de notificaciones.
@Getter
@ToString
public class NotificationResponse {
    private final boolean success;
    private final String message;
    private final String providerTransactionId;

    public NotificationResponse(boolean success, String message, String providerTransactionId) {
        this.success = success;
        this.message = message;
        this.providerTransactionId = providerTransactionId;
    }
}