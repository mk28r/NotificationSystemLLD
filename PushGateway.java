public class PushGateway implements NotificationGateway {
    @Override
    public void send(Notification notification){
        String PushToken = notification.getRecipient().getPushToken()
                .orElseThrow(() -> new IllegalArgumentException("PushTokenis required for Push notification."));
        System.out.println("--- Sending Push ---");
        System.out.println("To: " + PushToken);
        System.out.println("Subject: " + notification.getSubject());
        System.out.println("Body: " + notification.getMessage());
        System.out.println("---------------------\n");
    }
}
