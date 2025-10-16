/*sets   
java.util.package
store unique elements
no duplicates allowed
syntax
set<String> setName = new HashSet<>();
*/

import java.util.*;

public class sets {
    public static void main(String[] args) {
        Set<String> fruits = new HashSet<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");
        fruits.add("Apple"); // duplicate

        System.out.println(fruits);
        System.out.println(fruits.size());
        System.out.println(fruits.isEmpty());
        System.out.println(fruits.remove("Mango"));
    }
}


