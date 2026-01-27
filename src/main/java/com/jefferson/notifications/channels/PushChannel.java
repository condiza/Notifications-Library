package com.jefferson.notifications.channels;

import com.jefferson.notifications.core.*;
import com.jefferson.notifications.providers.Provider;

public class PushChannel implements NotificationChannel {
    //proveedor encaragdo del envio de notificaciones
    private final Provider provider;

    //crea el puente con el proveedor
    public PushChannel(Provider provider) {
        this.provider = provider;
    }

    //envia la notificacion de forma asincrona
    @Override
    public NotificationResponse send(NotificationRequest request) {
        return provider.dispatch(request);
    }
}