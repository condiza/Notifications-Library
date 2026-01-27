package com.jefferson.notifications.channels;

import com.jefferson.notifications.core.*;
import com.jefferson.notifications.providers.Provider;

public class EmailChannel implements NotificationChannel {

    /**
     * Esto se encarga de enviar emails. se inyecta por el coinstructor para mantener anostica la libreria
     * y asi facilitar el cambio de proveedor
     */
    private final Provider provider;

    public EmailChannel(Provider provider) {
        this.provider = provider;
    }

    /**
     * enviamos la notificacion por el email y retornamos el resultado
     */
    @Override
    public NotificationResponse send(NotificationRequest request) {

        // Validación de formato email
        if (!request.getRecipient().contains("@")) {
            return new NotificationResponse(
                    false,
                    "Invalid email format",
                    null
            );
        }

        // envío al proveedor configurado
        return provider.dispatch(request);
    }
}
