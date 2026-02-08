public class Entry<T> {
    private T value;
    private long expiryTime; // -1 means no expiry

    public Entry(T value, long expiryTime) {
        this.value = value;
        this.expiryTime = expiryTime;
    }

    public T getValue() {
        return value;
    }

    public long getExpiryTime() {
        return expiryTime;
    }

    public boolean isExpired() {
        return expiryTime != -1 && System.currentTimeMillis() > expiryTime;
    }
}

