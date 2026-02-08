import exceptions.*;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryDatabase<T> {

    private final Map<Integer, Entry<T>> store = new ConcurrentHashMap<>();
    private volatile boolean running = true;

    public void start() {
        running = true;
        System.out.println("Database STARTED");
    }

    public void stop() {
        running = false;
        System.out.println("Database STOPPED");
    }

    public void put(Integer key, T value, Long ttl) {
        if (!running)
            throw new DatabaseStoppedException("DB is stopped");

        long expiry = (ttl == null) ? -1 : System.currentTimeMillis() + ttl;
        store.put(key, new Entry<>(value, expiry));
        System.out.println("Inserted key " + key);
    }

    public T get(Integer key) {
        Entry<T> entry = store.get(key);
        if (entry == null)
            throw new KeyNotFoundException("Key not found");

        if (entry.isExpired()) {
            store.remove(key);
            return null;
        }
        return entry.getValue();
    }

    public void delete(Integer key) {
        if (!running)
            throw new DatabaseStoppedException("DB is stopped");

        if (store.remove(key) == null)
            throw new KeyNotFoundException("Key not found");

        System.out.println("Deleted key " + key);
    }

    public void cleanupExpired() {
        for (Integer key : store.keySet()) {
            Entry<T> entry = store.get(key);
            if (entry != null && entry.isExpired()) {
                store.remove(key);
            }
        }
    }
}

