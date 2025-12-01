import java.util.HashSet;
import java.util.Arrays;
import java.util.Iterator;

public class HashSetBasics {
    public static void main(String[] args) {

        // 1. CREATE a HashSet
        HashSet<String> fruits = new HashSet<>();

        // 2. ADD elements using add()
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        fruits.add("Mango");

        System.out.println("HashSet: " + fruits);

        // 3. Try to add DUPLICATE (will be ignored)
        boolean added = fruits.add("Apple");
        System.out.println("Adding duplicate 'Apple': " + added); // false
        System.out.println("HashSet after duplicate: " + fruits);

        // 4. CHECK if element exists
        if (fruits.contains("Banana")) {
            System.out.println("Banana is in the set!");
        }

        // 5. REMOVE an element
        fruits.remove("Orange");
        System.out.println("After removing Orange: " + fruits);

        // 6. GET SIZE of HashSet
        System.out.println("Number of elements: " + fruits.size());

        // 7. CHECK if empty
        System.out.println("Is set empty? " + fruits.isEmpty());

        // 8. ITERATE - Method 1: Enhanced for loop
        System.out.println("\nIterating with for-each:");
        for (String fruit : fruits) {
            System.out.println(fruit);
        }

        // 9. ITERATE - Method 2: Using Iterator
        System.out.println("\nIterating with Iterator:");
        Iterator<String> iterator = fruits.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        // 10. ITERATE - Method 3: Using forEach (Java 8+)
        System.out.println("\nIterating with forEach:");
        fruits.forEach(fruit -> System.out.println(fruit));

        // 11. CREATE HashSet from another collection
        HashSet<Integer> numbers = new HashSet<>(Arrays.asList(1, 2, 3, 4, 5, 5, 5));
        System.out.println("\nNumbers set (duplicates removed): " + numbers);

        // 12. SET OPERATIONS
        HashSet<Integer> set1 = new HashSet<>(Arrays.asList(1, 2, 3, 4, 5));
        HashSet<Integer> set2 = new HashSet<>(Arrays.asList(4, 5, 6, 7, 8));

        // Union (all elements from both sets)
        HashSet<Integer> union = new HashSet<>(set1);
        union.addAll(set2);
        System.out.println("\nUnion: " + union);

        // Intersection (common elements)
        HashSet<Integer> intersection = new HashSet<>(set1);
        intersection.retainAll(set2);
        System.out.println("Intersection: " + intersection);

        // Difference (elements in set1 but not in set2)
        HashSet<Integer> difference = new HashSet<>(set1);
        difference.removeAll(set2);
        System.out.println("Difference (set1 - set2): " + difference);

        // 13. CLEAR all elements
        fruits.clear();
        System.out.println("\nAfter clearing fruits: " + fruits);
        System.out.println("Is fruits empty now? " + fruits.isEmpty());

        // 14. PRACTICAL EXAMPLE 1: Remove duplicates from array
        System.out.println("\n--- Remove Duplicates Example ---");
        Integer[] array = { 1, 2, 3, 2, 4, 1, 5, 3 };
        HashSet<Integer> uniqueNumbers = new HashSet<>(Arrays.asList(array));
        System.out.println("Original array: " + Arrays.toString(array));
        System.out.println("Unique elements: " + uniqueNumbers);

        // 15. PRACTICAL EXAMPLE 2: Check for common elements
        System.out.println("\n--- Common Elements Example ---");
        HashSet<String> group1 = new HashSet<>(Arrays.asList("Alice", "Bob", "Charlie"));
        HashSet<String> group2 = new HashSet<>(Arrays.asList("Bob", "Diana", "Eve"));

        HashSet<String> commonMembers = new HashSet<>(group1);
        commonMembers.retainAll(group2);
        System.out.println("Common members: " + commonMembers);

        // 16. PRACTICAL EXAMPLE 3: Finding unique characters
        System.out.println("\n--- Unique Characters Example ---");
        String text = "hello world";
        HashSet<Character> uniqueChars = new HashSet<>();
        for (char c : text.toCharArray()) {
            if (c != ' ') { // Ignore spaces
                uniqueChars.add(c);
            }
        }
        System.out.println("Unique characters in '" + text + "': " + uniqueChars);
        System.out.println("Number of unique characters: " + uniqueChars.size());

        // 17. Convert HashSet to Array
        System.out.println("\n--- Convert to Array ---");
        HashSet<String> colors = new HashSet<>(Arrays.asList("Red", "Green", "Blue"));
        String[] colorArray = colors.toArray(new String[0]);
        System.out.println("Array from HashSet: " + Arrays.toString(colorArray));
    }
}