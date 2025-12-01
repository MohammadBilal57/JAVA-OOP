import java.util.HashMap;
import java.util.Map;

public class Hashmap {
    public static void main(String[] args) {

        // 1. CREATE a HashMap
        HashMap<String, Integer> ages = new HashMap<>();

        // 2. ADD key-value pairs using put()
        ages.put("Alice", 25);
        ages.put("Bob", 30);
        ages.put("Charlie", 35);
        ages.put("Diana", 28);

        System.out.println("HashMap: " + ages);

        // 3. GET a value using a key
        int aliceAge = ages.get("Alice");
        System.out.println("Alice's age: " + aliceAge);

        // 4. CHECK if a key exists
        if (ages.containsKey("Bob")) {
            System.out.println("Bob is in the map!");
        }

        // 5. CHECK if a value exists
        if (ages.containsValue(30)) {
            System.out.println("Someone is 30 years old!");
        }

        // 6. UPDATE a value (just use put with existing key)
        ages.put("Alice", 26); // Alice had a birthday!
        System.out.println("Updated Alice's age: " + ages.get("Alice"));

        // 7. REMOVE a key-value pair
        ages.remove("Charlie");
        System.out.println("After removing Charlie: " + ages);

        // 8. GET SIZE of HashMap
        System.out.println("Number of entries: " + ages.size());

        // 9. ITERATE through HashMap - Method 1: Using entrySet()
        System.out.println("\nIterating with entrySet():");
        for (Map.Entry<String, Integer> entry : ages.entrySet()) {
            System.out.println(entry.getKey() + " is " + entry.getValue() + " years old");
        }

        // 10. ITERATE - Method 2: Using keySet()
        System.out.println("\nIterating with keySet():");
        for (String name : ages.keySet()) {
            System.out.println(name + " -> " + ages.get(name));
        }

        // 11. ITERATE - Method 3: Using values()
        System.out.println("\nAll ages:");
        for (Integer age : ages.values()) {
            System.out.println(age);
        }

        // 12. GET with default value (if key doesn't exist)
        int eveAge = ages.getOrDefault("Eve", 0);
        System.out.println("\nEve's age (with default): " + eveAge);

        // 13. CHECK if empty
        System.out.println("Is map empty? " + ages.isEmpty());

        // 14. CLEAR all entries
        ages.clear();
        System.out.println("After clearing: " + ages);
        System.out.println("Is map empty now? " + ages.isEmpty());

        // 15. PRACTICAL EXAMPLE: Word frequency counter
        System.out.println("\n--- Word Frequency Example ---");
        String text = "hello world hello java world";
        HashMap<String, Integer> wordCount = new HashMap<>();

        for (String word : text.split(" ")) {
            wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        }

        System.out.println("Word frequencies: " + wordCount);
    }
}