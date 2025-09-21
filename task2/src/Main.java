import java.util.ArrayList;
import java.util.List;

public class Main<T> {
    private final List<T> list = new ArrayList<>();

    public synchronized void add(T element) {
        list.add(element);
    }

    public synchronized boolean remove(T element) {
        return list.remove(element);
    }

    public synchronized int size() {
        return list.size();
    }

    public synchronized List<T> getSnapshot() {
        return new ArrayList<>(list);
    }
}
