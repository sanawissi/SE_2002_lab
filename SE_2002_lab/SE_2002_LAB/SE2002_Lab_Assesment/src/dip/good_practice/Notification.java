public interface MessageService{
    public void send(String msg);
}

public interface NotificationService{
    public void notify(String message);
}

public class GmailService implements MessageService{
    public void send(String msg) { System.out.println("Gmail: " + msg); }
}

public class NotificationApp(){
    private final MessageService messageService;
    public NotificationApp(MessageService messageService){
        this.messageService=messageService;
    }
    public void print(String text){
        messageService.send(text);
    }


}