public class SeparateChainingMapDriver {
    public static void main(String[] args) {

        SeparateChainingMap<String, String> map =
            new SeparateChainingMap<>();

        // These three keys hash to the same bucket
        System.out.println("Bucket A: " + Math.abs("A".hashCode() % 11));
        System.out.println("Bucket L: " + Math.abs("L".hashCode() % 11));
        System.out.println("Bucket W: " + Math.abs("W".hashCode() % 11));

        // Insert entries to demonstrate collision handling
        System.out.println("put(A, Apple): " + map.put("A", "Apple"));
        System.out.println("put(L, Lemon): " + map.put("L", "Lemon"));
        System.out.println("put(W, Watermelon): " + map.put("W", "Watermelon"));

        // Retrieve values from the same bucket
        System.out.println("get(A): " + map.get("A"));
        System.out.println("get(L): " + map.get("L"));
        System.out.println("get(W): " + map.get("W"));

        // Update an existing value
        System.out.println("put(A, Apricot): " + map.put("A", "Apricot"));

        // Remove an entry
        System.out.println("remove(L): " + map.remove("L"));
        System.out.println("get(L): " + map.get("L"));

        // Check remaining entries
        System.out.println("Size: " + map.size());
    }
}