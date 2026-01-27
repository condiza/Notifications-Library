package com.jefferson.notifications.providers;


import com.jefferson.notifications.core.NotificationRequest;
import com.jefferson.notifications.core.NotificationResponse;

/**
 *Esta abstraccion permite desacoplar la logica de negocio de los detalles de implementacion de cada proveedor
 **/

public interface Provider {
    //ejecuta el envío de una notificación utilizando un proveedor específico.
    NotificationResponse dispatch(NotificationRequest request);
}