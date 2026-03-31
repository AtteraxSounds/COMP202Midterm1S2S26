package q1;

public class NotificationService {

    private static NotificationService instance;

    private NotificationService() {
        // private constructor
    }

    public static NotificationService getInstance() {
        // TODO:
        if(instance==null){
            instance= new NotificationService();
        }

       return instance;
    }

    public void sendNotification(Notifier notifier, String message) {
        notifier.send(message);
    }
}
