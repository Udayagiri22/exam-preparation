//Interface: Set<E> — part of java.util package.
//
//No duplicates: Each element is unique.
//
//No defined order: Some implementations are unordered.
//
//Implements Collection: So it inherits common methods like add(), remove(), contains(), etc.
//
//🧩 Common Implementations of Set:
//Implementation	Description
//HashSet	Fast, no guaranteed order of elements
//LinkedHashSet	Maintains insertion order
//TreeSet	Sorted set (elements are ordered using natural order or a comparator)

import java.util.*;

public class sers {
    public static void main(String[] args) {
        // Creating a HashSet
        Set<String> fruits = new HashSet<>();

        // Adding elements
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        fruits.add("Mango");

        // Trying to add duplicate
        fruits.add("Apple"); // This will be ignored

        // Display the set
        System.out.println("Fruits set: " + fruits);

        // Check if an element exists
        System.out.println("Contains Banana? " + fruits.contains("Banana"));

        // Remove an element
        fruits.remove("Orange");

        // Display after removal
        System.out.println("After removal: " + fruits);

        // Size of the set
        System.out.println("Size of set: " + fruits.size());

        // Iterate over the set
        System.out.println("Iterating:");
        for (String fruit : fruits) {
            System.out.println(fruit);
        }
    }
}
