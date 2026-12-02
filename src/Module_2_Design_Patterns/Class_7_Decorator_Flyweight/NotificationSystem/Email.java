package Module_2_Design_Patterns.Class_7_Decorator_Flyweight.NotificationSystem;

public class Email implements Notification {
    @Override
    public void send(String user, String message) {
        System.out.println("Sending Notif Via Email from: " + user + " Message: " + message);
    }
}