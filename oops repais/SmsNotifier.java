public class SmsNotifier implements Notifier {
    @Override
    public void send(String message) {
        System.out.println("Sending SMS notification: " + message);
    }
}