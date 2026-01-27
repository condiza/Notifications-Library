package com.jefferson.notifications;

import com.jefferson.notifications.channels.EmailChannel;
import com.jefferson.notifications.channels.PushChannel;
import com.jefferson.notifications.channels.SmsChannel;
import com.jefferson.notifications.core.ChannelType;
import com.jefferson.notifications.config.NotificationService;
import com.jefferson.notifications.core.NotificationRequest;
import com.jefferson.notifications.core.NotificationResponse;
import com.jefferson.notifications.providers.MockFirebasePushProvider;
import com.jefferson.notifications.providers.MockSendGridProvider;
import com.jefferson.notifications.providers.MockTwilioSmsProvider;

import java.util.concurrent.ExecutionException;
// muestra del uso básico de la librería de notificaciones
public class NotificationApp {

    public static void main(String[] args) throws ExecutionException, InterruptedException {

        // inicializacion del servicio de notificaciones
        NotificationService service = new NotificationService();

        // resgistro del los canales con su proveedor simulado
        service.registerChannel(ChannelType.EMAIL,
                new EmailChannel(new MockSendGridProvider("SG.123456")));

        service.registerChannel(ChannelType.SMS,
                new SmsChannel(new MockTwilioSmsProvider("AC_RE_987")));

        service.registerChannel(ChannelType.PUSH,
                new PushChannel(new MockFirebasePushProvider()));

        // construccion de una notificacion de email
        NotificationRequest emailReq = NotificationRequest.builder()
                .recipient("test@example.com")
                .title("Bienvenida")
                .message("Hola, gracias por unirte.")
                .build();

        // envio sincrono
        System.out.println("--- Probando Email Sincrónico ---");
        NotificationResponse response =
                service.notify(ChannelType.EMAIL, emailReq);
        System.out.println("Resultado: " + response);

        // notificacion de SMS
        System.out.println("\n--- Probando SMS Asíncrono ---");
        NotificationRequest smsReq = NotificationRequest.builder()
                .recipient("+51999888777")
                .message("Tu código de verificación es 1234")
                .build();

        // Envio asincrono
        service.notifyAsync(ChannelType.SMS, smsReq)
                .thenAccept(res -> System.out.println("Resultado Asíncrono SMS: " + res));

        //espera para permitir finalizar la ejecucion asincrona
        Thread.sleep(1000);
    }
}
