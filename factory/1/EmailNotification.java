public class EmailNotification extends Notification {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public boolean send() {
        Map<String, String> headers = new HashMap<>();
        headers.put("Subject", "Notificación");
        headers.put("Content-Type", "text/plain");
        return SmtpClient.sendEmail(recipient, headers, message);
    }
}
