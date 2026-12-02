package Module_2_Design_Patterns.Class_7_Decorator_Flyweight.NotificationSystem;

public class SMS implements Notification {
    @Override
    public void send(String user, String message) {
        System.out.println("Sending Notif Via SMS from: " + user + " Message: " + message);
    }
}