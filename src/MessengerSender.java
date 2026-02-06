public class MessengerSender implements MessageSender {
    @Override
    public void send(String message) {
        System.out.println("Messenger: " + message);
    }
}
