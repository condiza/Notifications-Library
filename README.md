
# Notifications Library

  ![Java 21](https://img.shields.io/badge/Java-21-orange.svg?style=for-the-badge&logo=openjdk)
    ![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white)
    ![License](https://img.shields.io/badge/License-MIT-green.svg?style=for-the-badge)

    Librería Java agnóstica a frameworks diseñada para unificar el envío de notificaciones.
    Proporciona una abstracción que permite intercambiar canales (Email, SMS, Push) y proveedores (SendGrid, Twilio, Firebase) de forma transparente.

---

## 🐳 Docker (Ejecución Instantánea)
El proyecto puede ejecutarse dentro de un contenedor Docker sin requerir Java o Maven instalados localmente. (`NotificationApp`)

**1. Construir la imagen de la librería:**
```
docker build -t notifications-lib .
```
2. Ejecutar la aplicación de ejemplo:
```
docker run -it notifications-lib
```
---

## 🧠 Filosofía de Diseño y Arquitectura

El diseño se basa en la **mantenibilidad** y el **desacoplamiento total**. Cumple con los principios **SOLID** y utiliza patrones de diseño clásicos para resolver la extensibilidad.

### 🛠️ Patrones de Diseño Aplicados
* **Bridge Pattern:** Separa la abstracción del canal de la implementación del proveedor.
* **Strategy Pattern:** Cada canal (`Email`, `Sms`, `Push`) encapsula su propia lógica de validación.
* **Facade Pattern:** `NotificationService` centraliza la complejidad para el usuario final.
* **Fluent Builder:** Uso de Lombok para construir peticiones claras y legibles.

---

## 📂 Estructura del Proyecto



| Paquete | Responsabilidad |
| :--- | :--- |
| `channels` | Lógica de negocio y validación por tipo de medio. |
| `providers` | Adaptadores para servicios externos (Implementaciones Mock). |
| `core` | Modelos de datos, Enums y respuestas estandarizadas. |
| `config` | Punto de entrada y gestión de registro de canales. |
| `exceptions` | Control de errores personalizado. |

---

## 🚀 Guía de Inicio Rápido

### 1️⃣ Configuración Programática
Al ser una librería pura, la configuración se realiza mediante código (Dependency Injection manual):

```java
// Instanciar el servicio fachada
NotificationService service = new NotificationService();

// Registrar estrategias de envío
service.registerChannel(ChannelType.EMAIL, new EmailChannel(new MockSendGridProvider("API-KEY-123")));
service.registerChannel(ChannelType.SMS, new SmsChannel(new MockTwilioSmsProvider("AC_SID_99")));

```

### 2️⃣ Crear una Petición

```java
NotificationRequest request = NotificationRequest.builder()
        .recipient("dev@jefferson.com")
        .title("Alerta de Seguridad")
        .message("Se ha detectado un inicio de sesión inusual.")
        .build();

```

### 3️⃣ Métodos de Envío

Ofrecemos soporte para operaciones síncronas y asíncronas nativas:

```java
// Opción Síncrona
NotificationResponse response = service.notify(ChannelType.EMAIL, request);

// Opción Asíncrona (No bloqueante)
service.notifyAsync(ChannelType.SMS, request)
       .thenAccept(res -> System.out.println("Confirmación: " + res.isSuccess()));

```

---

## 🧪 Estrategia de Testing

La librería garantiza la estabilidad mediante **Tests Unitarios** robustos con **JUnit 5** y **Mockito**.

* ✅ **Validaciones:** Comprobación de formatos de email y longitud de teléfonos.
* ✅ **Aislamiento:** Uso de Mocks para evitar dependencias de red.
* ✅ **Resiliencia:** Manejo de excepciones cuando un proveedor falla.

Para ejecutar las pruebas:

```bash
mvn test

```

## ⚙️ Requisitos Técnicos

* **JDK:** 21 (LTS)
* **Build Tool:** Maven 3.9+
* **Dependencias:** Lombok, SLF4J, JUnit 5.

---

## 👤 Autor

**Jefferson David Condiza Quintero**

