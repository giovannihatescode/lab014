import java.util.ArrayList;
import java.util.LinkedList;

public class SeparateChainingMap<K, V> implements MapADT<K, V> {

    private ArrayList<LinkedList<Entry<K, V>>> table;
    private int size = 0;
    private final int N = 11;

    // Create 11 empty buckets
    public SeparateChainingMap() {
        table = new ArrayList<>(N);

        for (int i = 0; i < N; i++) {
            table.add(new LinkedList<Entry<K, V>>());
        }
    }

    // Calculate the bucket index
    private int hash(K key) {
        return Math.abs(key.hashCode() % N);
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    // Search for a key inside its bucket
    public V get(K key) {
        int h = hash(key);

        LinkedList<Entry<K, V>> bucket = table.get(h);

        for (Entry<K, V> entry : bucket) {
            if (entry.getKey().equals(key)) {
                return entry.getValue();
            }
        }

        return null;
    }

    // Insert a new entry or update an existing one
    public V put(K key, V value) {
        int h = hash(key);

        LinkedList<Entry<K, V>> bucket = table.get(h);

        for (Entry<K, V> entry : bucket) {
            if (entry.getKey().equals(key)) {
                return entry.setValue(value);
            }
        }

        bucket.addFirst(new Entry<K, V>(key, value));
        size++;

        return null;
    }

    // Remove an entry from its bucket
    public V remove(K key) {
        int h = hash(key);

        LinkedList<Entry<K, V>> bucket = table.get(h);

        Entry<K, V> toRemove = null;

        for (Entry<K, V> entry : bucket) {
            if (entry.getKey().equals(key)) {
                toRemove = entry;
                break;
            }
        }

        if (toRemove != null) {
            V oldValue = toRemove.getValue();
            bucket.remove(toRemove);
            size--;

            return oldValue;
        }

        return null;
    }
}