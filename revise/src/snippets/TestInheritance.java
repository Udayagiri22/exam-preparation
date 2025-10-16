 package snippets;
 import java.lang.*;

class Animal {
    public void speak() {
        System.out.println("Animal speaks");
    }
}

class Dog extends Animal {
    public void speak() {
        System.out.println("Dog barks");
    }
}

public class TestInheritance {
    public static void main(String[] args) {
        Animal a = new Dog(); // Polymorphism
        a.speak();            // Output: Dog barks
    }
}
