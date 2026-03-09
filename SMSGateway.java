public class SMSGateway implements NotificationGateway {
    @Override
    public void send(Notification notification){
        String phoneNumber = notification.getRecipient().getPhoneNumber()
                .orElseThrow(() -> new IllegalArgumentException("phoneNumber is required for SMS notification."));
        System.out.println("--- Sending SMS ---");
        System.out.println("To: " + phoneNumber);
        System.out.println("Subject: " + notification.getSubject());
        System.out.println("Body: " + notification.getMessage());
        System.out.println("---------------------\n");
    }
}
