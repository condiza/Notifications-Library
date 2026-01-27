package com.jefferson.notifications.providers;

import com.jefferson.notifications.core.*;
//Esto emula el envio de correos electronicos de un servicio real
public class MockEmailProvider implements Provider {
    @Override
    public NotificationResponse dispatch(NotificationRequest request) {
        System.out.println("Simulando envío de Email a: " + request.getRecipient());
        return new NotificationResponse(
                true,
                "Email sent successfully via MockProvider",
                "MSG-12345");
    }
}