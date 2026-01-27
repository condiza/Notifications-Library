package com.jefferson.notifications.providers;

import com.jefferson.notifications.core.*;
// emula el envío de mensajes SMS utilizando Twilio
public class MockTwilioSmsProvider implements Provider {
    // identificador de cuenta simulado de Twilio
    private final String accountSid;

    // nueva instancia del proveedor simulado de Twilio
    public MockTwilioSmsProvider(String accountSid) {
        this.accountSid = accountSid;
    }

    @Override
    public NotificationResponse dispatch(NotificationRequest request) {
        System.out.println("[SMS MOCK] Enviando mensaje a: " + request.getRecipient());
        return new NotificationResponse(
                true,
                "SMS enviado vía Twilio",
                "TW-" + System.currentTimeMillis());
    }
}