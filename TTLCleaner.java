public class TTLCleaner extends Thread {

    private final InMemoryDatabase<?> db;
    private volatile boolean running = true;

    public TTLCleaner(InMemoryDatabase<?> db) {
        this.db = db;
    }

    public void stopCleaner() {
        running = false;
    }

    @Override
    public void run() {
        while (running) {
            db.cleanupExpired();
            try {
                Thread.sleep(1000);
            } catch (InterruptedException ignored) {}
        }
    }
}

