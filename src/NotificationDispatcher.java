import java.util.List;

public class NotificationDispatcher {
    private final List<MessageSender> senders;

    public NotificationDispatcher(List<MessageSender> senders) {
        this.senders = senders;
    }

    public void sendNotification(String message) {
        for(MessageSender sender : senders) {
            sender.send(message);
        }
    }
}
