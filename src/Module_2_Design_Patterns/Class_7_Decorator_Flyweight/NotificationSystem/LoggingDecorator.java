package Module_2_Design_Patterns.Class_7_Decorator_Flyweight.NotificationSystem;

public class LoggingDecorator extends NotificationDecorator {
    public LoggingDecorator(Notification wrappedNotification) {
        super(wrappedNotification);
    }

    @Override
    public void send(String user, String message) {
        System.out.println("[LOG]: Sending Message to " + user);
        wrappedNotification.send(user, message);
    }
}