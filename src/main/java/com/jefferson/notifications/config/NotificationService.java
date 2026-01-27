package com.jefferson.notifications.config;

import com.jefferson.notifications.channels.NotificationChannel;

import com.jefferson.notifications.core.ChannelType;
import com.jefferson.notifications.core.NotificationRequest;
import com.jefferson.notifications.core.NotificationResponse;

import java.util.EnumMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public class NotificationService {
    //asociamos cada canal con su implementacion correcta
    private final Map<ChannelType, NotificationChannel> channels =
            new EnumMap<>(ChannelType.class);

    // registramos un canal de notificaciones en el sistema, esto nos permite configurar el el sistema de forma dinamica
    public void registerChannel(ChannelType type, NotificationChannel channel) {
        channels.put(type, channel);
    }

    /**enviamos una notificacion. este metodo slecciona el canal correspondiente y delega el envio
     *
     * @param type Tipo del canal por el que se envia la notificacion
     * @param request Datos de la notificacion a enviar
     * @return resultado del envio
     */
    public NotificationResponse notify(ChannelType type, NotificationRequest request) {
        NotificationChannel channel = channels.get(type);
        if (channel == null) {
            throw new IllegalArgumentException("Canal no soportado: " + type);
        }
        return channel.send(request);
    }

    //este metodo permite ejecutar envios en un hilo separados, evitando bloquear el principal
    public CompletableFuture<NotificationResponse> notifyAsync(
            ChannelType type,
            NotificationRequest request
    ) {
        NotificationChannel channel = channels.get(type);
        if (channel == null) {
            throw new IllegalArgumentException("Canal no soportado: " + type);
        }
        return channel.sendAsync(request);
    }
}
