package com.jefferson.notifications;

import com.jefferson.notifications.channels.EmailChannel;
import com.jefferson.notifications.core.NotificationRequest;
import com.jefferson.notifications.core.NotificationResponse;
import com.jefferson.notifications.providers.Provider;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// Prueba que EmailChannel valida correctamente el formato del email y solo delega al proveedor cuando el email es válido.
class EmailChannelTest {

    // validacion cuando el email no es valido
    @Test
    void shouldFailWhenEmailIsInvalid() {
        Provider fakeProvider = request ->
                new NotificationResponse(true, "SHOULD NOT HAPPEN", "TX");

        EmailChannel channel = new EmailChannel(fakeProvider);

        NotificationRequest request = NotificationRequest.builder()
                .recipient("not-an-email")
                .message("Hola")
                .build();

        NotificationResponse response = channel.send(request);

        assertFalse(response.isSuccess());
        assertEquals("Invalid email format", response.getMessage());
    }

    // valida la delegacion del al proveedor cuando el email es valido
    @Test
    void shouldSendEmailWhenValid() {
        Provider fakeProvider = request ->
                new NotificationResponse(true, "SENT", "EMAIL-1");

        EmailChannel channel = new EmailChannel(fakeProvider);

        NotificationRequest request = NotificationRequest.builder()
                .recipient("test@example.com")
                .message("Hola")
                .build();

        NotificationResponse response = channel.send(request);

        assertTrue(response.isSuccess());
        assertEquals("SENT", response.getMessage());
    }
}
