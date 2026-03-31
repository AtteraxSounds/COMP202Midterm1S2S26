package q3;
//TODO: Remove direct dependency on SMSService
//Depend on NotificationService abstraction
//Use constructor injection
public class AppointmentManager {


    private NotificationService service;

    public AppointmentManager(NotificationService service){
        this.service=service;
    }

    public void notifyPatient(String message) {
        service.send(message);
    }


}

