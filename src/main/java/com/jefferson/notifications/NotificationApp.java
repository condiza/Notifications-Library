package com.jefferson.notifications;

import com.jefferson.notifications.channels.EmailChannel;
import com.jefferson.notifications.channels.PushChannel;
import com.jefferson.notifications.channels.SmsChannel;
import com.jefferson.notifications.config.NotificationService;
import com.jefferson.notifications.core.ChannelType;
import com.jefferson.notifications.core.NotificationRequest;
import com.jefferson.notifications.core.NotificationResponse;
import com.jefferson.notifications.providers.MockFirebasePushProvider;
import com.jefferson.notifications.providers.MockSendGridProvider;
import com.jefferson.notifications.providers.MockTwilioSmsProvider;

import java.util.Scanner;

public class NotificationApp {

    public static void main(String[] args) {

        // se realiza el registro dinamico de las claves
        NotificationService service = new NotificationService();

        service.registerChannel(ChannelType.EMAIL,
                new EmailChannel(new MockSendGridProvider("SG-KEY")));

        service.registerChannel(ChannelType.SMS,
                new SmsChannel(new MockTwilioSmsProvider("TW-SID")));

        service.registerChannel(ChannelType.PUSH,
                new PushChannel(new MockFirebasePushProvider()));

        Scanner scanner = new Scanner(System.in);

        // creamos un menu para el envio de los mensajes por defecto o personalizados
        while (true) {
            System.out.println("\nSeleccione una opción:");
            System.out.println("1. Enviar Email");
            System.out.println("2. Enviar SMS");
            System.out.println("3. Enviar Push");
            System.out.println("4. Enviar mensajes por defecto");
            System.out.println("0. Salir");

            int option = scanner.nextInt();
            scanner.nextLine();
            String affair = null;

            if (option == 0) {
                System.out.println("Saliendo del sistema...");
                break;
            }

            if (option == 4) {
                sendDefaultMessages(service);
                continue;
            }

            ChannelType type = switch (option) {
                case 1 -> ChannelType.EMAIL;
                case 2 -> ChannelType.SMS;
                case 3 -> ChannelType.PUSH;
                default -> {
                    System.out.println("Opción inválida");
                    yield null;
                }
            };

            if (type == null) continue;

            NotificationResponse response;

            // reintento en caso de fallo
            do {
                System.out.print("Destinatario: ");
                String recipient = scanner.nextLine();

                if(option == 1) {
                    System.out.print("Asusto: ");
                    affair = scanner.nextLine();
                }

                System.out.print("Mensaje: ");
                String message = scanner.nextLine();

                NotificationRequest request = NotificationRequest.builder()
                        .recipient(recipient)
                        .title(affair)
                        .message(message)
                        .build();

                response = service.notify(type, request);

                System.out.println(response);

                if (!response.isSuccess()) {
                    System.out.println("⚠ Error, intente nuevamente...\n");
                }

            } while (!response.isSuccess());
        }
    }


    // envios de mensajes por defecto
    private static void sendDefaultMessages(NotificationService service) {

        System.out.println("Enviando mensajes por defecto...\n");

        NotificationRequest emailRequest = NotificationRequest.builder()
                .recipient("default@email.com")
                .title("Mensaje por defecto")
                .message("Este es un email por defecto")
                .build();

        NotificationRequest smsRequest = NotificationRequest.builder()
                .recipient("+51999999999")
                .message("SMS por defecto")
                .build();

        NotificationRequest pushRequest = NotificationRequest.builder()
                .recipient("DEVICE_TOKEN_123")
                .message("Push notification por defecto")
                .build();

        System.out.println("Email -> " +
                service.notify(ChannelType.EMAIL, emailRequest));

        System.out.println("SMS -> " +
                service.notify(ChannelType.SMS, smsRequest));

        System.out.println("Push -> " +
                service.notify(ChannelType.PUSH, pushRequest));
    }
}
