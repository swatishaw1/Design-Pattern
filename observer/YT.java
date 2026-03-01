import java.util.HashMap;
import java.util.Map;

public class YT implements Subject {
    Map<String, Observer> subscribers = new HashMap<>();

    @Override
    public void subscribe(Observer ob) {
        this.subscribers.put(((Subscriber) ob).getName(), ob);
    }

    @Override
    public void unSubscribe(Observer ob) {
        this.subscribers.remove(((Subscriber) ob).getName());
    }

    @Override
    public void notifyChanges(String title) {
        for (Observer ob : subscribers.values()) {
            ob.notified(title);
        }
    }
}
