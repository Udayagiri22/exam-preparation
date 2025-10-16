/*list

- Ordered collection
- Allows duplicates
- Access by index
- Examples: ArrayList, LinkedList, Vector
 ex: Like a row of students with roll numbers— you can call roll number 3 directly.


sets 

- Unordered or sorted
- No duplicates allowed
- No index-based access
- Examples: HashSet, LinkedHashSet, TreeSet
 ex: Like a wedding guest list — each name is unique, no repeats

queue


- Follows FIFO (First In First Out)
- Used for scheduling, buffering
- Examples: LinkedList, PriorityQueue, ArrayDeque
 ex: Like a line at the ATM — first person goes first


map


- Stores key-value pairs
- Keys must be unique, values can repeat
- Not part of Collection interface
- Examples: HashMap, TreeMap, LinkedHashMap
ex: Like a phonebook — you search by name (key) to get the number (value)


array list


- It's like a flexible array.
- You can add, remove, and access items easily.
  allows duplicates
- It grows automatically when you add more elements.
Telugu-style analogy:
	
Regular array is like a dabba with fixed size.
ArrayList is like a dabba that expands when needed — no tension!

add(E e);               // Add element to end
add(int index, E e);    // Add at specific index
get(int index);         // Get element at index
remove(int index);      // Remove by index
remove(Object o);       // Remove by value
set(int index, E e);    // Replace element
size();                 // Number of elements
contains(E e);          // Check if element exists
clear();                // Remove all elements
isEmpty();              // Check if list is empty



linked list


- It's like a chain of boxes.
- Each box (called a node) stores:
- The data
- A link to the next box
- A link to the previous box
Like a train  — each bogie knows its front and back neighbor. You can easily add or remove bogies from either side.



Simple Methods


- add() → Add to end
- addFirst() → Add to beginning
- addLast() → Add to end
- remove() → Remove first
- removeFirst() / removeLast() → Remove from ends
- get(index) → Get item by position
- clear() → Remove all
- size() → Count of items



vector


- Vector is like an ArrayList, but it is thread-safe.
- It stores elements in order, allows duplicates, and grows automatically.
- All methods are synchronized — safe for multi-threaded programs.

methods

- add() → Add item
- add(index, item) → Add at position
- get(index) / elementAt(index) → Get item
- remove(index or item) → Remove item
- firstElement() / lastElement() → Get first/last
- contains(item) → Check if exists
- size() → Count of items
- clear() → Remove all

stack


- You add to the top → push()
- You remove from the top → pop()
- You see the top item → peek()
- It follows LIFO → Last In, First Out


methods
- push(item) → Add to top
- pop() → Remove top item
- peek() → See top item
- empty() → Check if stack is empty
- search(item) → Find position from top (1-based)*/












import java.util.*;

public class collectionss {
    public static void main(String[] args) {
        // ArrayList demo
        /*ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("Apple");
        arrayList.add("Banana");
        arrayList.add(1, "Mango");
        System.out.println("ArrayList: " + arrayList);
        System.out.println("Get index 1: " + arrayList.get(1));
        arrayList.set(1, "Grapes");
        arrayList.remove("Banana");
        System.out.println("After changes: " + arrayList);
        System.out.println("Contains 'Apple'? " + arrayList.contains("Apple"));
        System.out.println("Size: " + arrayList.size());
        arrayList.clear();
        System.out.println("After clear: " + arrayList);

        System.out.println("\n-----------------------------\n");

        // LinkedList demo
        LinkedList<String> linkedList = new LinkedList<>();
        linkedList.add("Dog");
        linkedList.addFirst("Cat");
        linkedList.addLast("Rabbit");
        System.out.println("LinkedList: " + linkedList);
        System.out.println("First: " + linkedList.getFirst());
        System.out.println("Last: " + linkedList.getLast());
        linkedList.removeFirst();
        linkedList.removeLast();
        System.out.println("After removals: " + linkedList);
        linkedList.set(0, "Parrot");
        System.out.println("After set: " + linkedList);
        System.out.println("Size: " + linkedList.size());
        linkedList.clear();
        System.out.println("After clear: " + linkedList);

        System.out.println("\n-----------------------------\n");

        // Vector demo
        Vector<String> vector = new Vector<>();
        vector.add("Red");
        vector.add("Green");
        vector.add(1, "Blue");
        System.out.println("Vector: " + vector);
        System.out.println("Element at 1: " + vector.elementAt(1));
        System.out.println("First: " + vector.firstElement());
        System.out.println("Last: " + vector.lastElement());
        vector.set(1, "Yellow");
        vector.remove("Green");
        System.out.println("After changes: " + vector);
        System.out.println("Contains 'Red'? " + vector.contains("Red"));
        System.out.println("Size: " + vector.size());
        vector.clear();
        System.out.println("After clear: " + vector);
    }
}*/
    	
    	Stack<String> stack = new Stack<>();

        stack.push("Apple");
        stack.push("Banana");
        stack.push("Mango");

        System.out.println(stack);         // [Apple, Banana, Mango]
        System.out.println(stack.pop());   // Removes Mango
        System.out.println(stack.peek());  // Shows Banana
        System.out.println(stack.empty()); // false
    }
}
