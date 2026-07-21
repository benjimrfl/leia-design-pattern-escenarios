public class NotificationService {
    public void notifyUser(String type, String recipient, String message) {
        Notification notification;
        if (type.equalsIgnoreCase("sms")) {
            notification = new SMSNotification(recipient, message);
        } else if (type.equalsIgnoreCase("email")) {
            notification = new EmailNotification(recipient, message);
        } else if (type.equalsIgnoreCase("push")) {
            notification = new PushNotification(recipient, message);
        } else {
            throw new IllegalArgumentException("Tipo de notificación no válido: " + type);
        }
        boolean success = notification.send();
        if (!success) {
            ErrorLogger.log("Error al enviar notificación a " + recipient);
        }
    }
} // New notification types (e.g., in-app, voice, wearable alerts) could be introduced, making direct instantiation unmanageable.
