package q1;

public class SMSDecorator extends NotifierDecorator {

    public SMSDecorator(Notifier notifier) {
        super(notifier);
    }

    @Override
    public void send(String message) {
        // TODO:
        super.send(message);
        System.out.println("Sending SMS: "+message);
        // 1. Call parent behavior
        // 2. Add SMS sending functionality
    }
}
