package com.jefferson.notifications.channels;

import com.jefferson.notifications.core.*;
import com.jefferson.notifications.providers.Provider;

public class SmsChannel implements NotificationChannel {
    //proveedor encaragdo del envio de notificaciones
    private final Provider provider;

    //creacion del puente con el proveedor
    public SmsChannel(Provider provider) {
        this.provider = provider;
    }

    //realiza el envio de una notificacion SMS realizando la validacion del numero de telefono antes de delegar al proveedor
    @Override
    public NotificationResponse send(NotificationRequest request) {
        if (request.getRecipient().length() < 8) {
            return new NotificationResponse(false, "Invalid phone number", null);
        }
        return provider.dispatch(request);
    }
}