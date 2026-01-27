package com.jefferson.notifications;

import com.jefferson.notifications.channels.NotificationChannel;
import com.jefferson.notifications.config.NotificationService;
import com.jefferson.notifications.core.ChannelType;
import com.jefferson.notifications.core.NotificationRequest;
import com.jefferson.notifications.core.NotificationResponse;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

//Prueba el comportamiento del servicio ante una configuración válida, asegurando que no introduce lógica adicional sobre el canal
class NotificationServiceTest {

    @Test
    void shouldSendNotificationUsingRegisteredChannel() {
        NotificationService service = new NotificationService();

        NotificationChannel fakeChannel = request ->
                new NotificationResponse(true, "OK", "TX-123");

        service.registerChannel(ChannelType.EMAIL, fakeChannel);

        NotificationRequest request = NotificationRequest.builder()
                .recipient("test@example.com")
                .message("Hola")
                .build();

        NotificationResponse response =
                service.notify(ChannelType.EMAIL, request);

        assertTrue(response.isSuccess());
        assertEquals("OK", response.getMessage());
        assertEquals("TX-123", response.getProviderTransactionId());
    }
}
