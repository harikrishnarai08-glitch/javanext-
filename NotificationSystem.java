abstract class Notification {
    private String recipient;
    private String sender;
    public Notification(String sender, String recipient) {
        if (sender == null || sender.isEmpty() || recipient == null || recipient.isEmpty()) {
            throw new IllegalArgumentException("Sender and recipient must be provided.");
        }
        this.sender = sender;
        this.recipient = recipient;
    }
    public String getRecipient() {
        return recipient;
    }
    public String getSender() {
        return sender;
    }
    public abstract void send(String message);
}
class EmailNotification extends Notification {
    public EmailNotification(String sender, String recipient) {
        super(sender, recipient);
    }
    @Override
    public void send(String message) {
        if (message == null || message.isEmpty()) {
            throw new IllegalArgumentException("Message cannot be empty.");
        }
        System.out.println("Email sent to " + getRecipient() + " from " + getSender() + ": " + message);
    }
}
class SMSNotification extends Notification {
    public SMSNotification(String sender, String recipient) {
        super(sender, recipient);
    }
    @Override
    public void send(String message) {
        if (message == null || message.isEmpty()) {
            throw new IllegalArgumentException("Message cannot be empty.");
        }
        System.out.println("SMS sent to " + getRecipient() + " from " + getSender() + ": " + message);
    }
}
class PushNotification extends Notification {
    public PushNotification(String sender, String recipient) {
        super(sender, recipient);
    }
    @Override
    public void send(String message) {
        if (message == null || message.isEmpty()) {
            throw new IllegalArgumentException("Message cannot be empty.");
        }
        System.out.println("Push notification sent to " + getRecipient() + " from " + getSender() + ": " + message);
    }
}
public class NotificationSystem {
    public static void main(String[] args) {
        try {
            Notification n1 = new EmailNotification("manavgrg69@gmail.com", "admin@egmail.com");
            Notification n2 = new SMSNotification("System", "9807459082");
            Notification n3 = new PushNotification("AppServer", "manav123");

            n1.send("Welcome to our service!");
            n2.send("Your OTP is 123456");
            n3.send("You have a new message.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}