public class Main {
    public static void main(String[] args) {
        UrgentEmailNotificationSender urgentEmail = new UrgentEmailNotificationSender();
        urgentEmail.send("Server is down");

        NormalSmsNotificationSender normalSms = new NormalSmsNotificationSender();
        normalSms.send("Your package has shipped");

        UrgentSmsNotificationSender urgentSms = new UrgentSmsNotificationSender();
        urgentSms.send("Security breach detected");
    }
} // A new urgency level (critical, with automated phone calls) and a new channel (push notifications) are both being planned, which would double the number of sender classes needed today.
