import java.util.ArrayList;

public class UnsortedListMap<K, V> implements MapADT<K, V> {

    private ArrayList<Entry<K, V>> list = new ArrayList<>();

    // Search for the index of a key
    private int findEntryIndex(K key) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getKey().equals(key)) {
                return i;
            }
        }
        return -1;
    }

    public int size() {
        return list.size();
    }

    public boolean isEmpty() {
        return list.isEmpty();
    }

    // Retrieve the value of a key
    public V get(K key) {
        int i = findEntryIndex(key);
        return (i != -1) ? list.get(i).getValue() : null;
    }

    // Remove an entry and return its value
    public V remove(K key) {
        int i = findEntryIndex(key);

        if (i != -1) {
            V oldValue = list.get(i).getValue();
            list.remove(i);
            return oldValue;
        }

        return null;
    }

    // Insert or update an entry
    public V put(K key, V value) {

        // Search for an existing key
        int i = findEntryIndex(key);

        // Update the value if the key exists
        if (i != -1) {
            return list.get(i).setValue(value);
        }

        // Otherwise, add a new entry
        list.add(new Entry<K, V>(key, value));

        return null;
    }
}