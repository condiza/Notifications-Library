package com.jefferson.notifications.exceptions;

//exepccion personalizada que representa errores ocurridos
public class NotificationException extends RuntimeException {
    public NotificationException(String message) {
        super(message);
    }
}