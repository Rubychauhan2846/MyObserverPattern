package observerClass;
import Interface.Observer;

public class LoggingService implements Observer {
    @Override
    public void update(String message) {
        System.out.println("[LoggingService] Logged event: " + message);
    }
}
