package q3;

public class EmailService implements NotificationService{
    public void send(String message){
        System.out.println("Sending Email: "+message );
    }
}
//TODO: Create a class named EmailService.
//
//Requirements:
//
//Must implement NotificationService
//Print: "Sending Email: " + message
