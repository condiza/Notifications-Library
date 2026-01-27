package com.jefferson.notifications.providers;

import com.jefferson.notifications.core.*;
//emula el envío de notificaciones push mediante Firebase Cloud Messaging
public class MockFirebasePushProvider implements Provider {
    @Override
    public NotificationResponse dispatch(NotificationRequest request) {
        System.out.println("[PUSH MOCK] Enviando notificación al token: " + request.getRecipient());
        return new NotificationResponse(
                true,
                "Push enviado vía FCM",
                "FCM-7788");
    }
}