package com.jefferson.notifications.core;

import lombok.Builder;
import lombok.Getter;
import java.util.Map;

// esta es la definicion del "contarto" de ingreso de datos necesarios para crear y enviar una notificacion
@Getter
@Builder
public class NotificationRequest {
    private final String recipient;
    private final String title;
    private final String message;
    private final Map<String, Object> metadata;
}