package snippets;

class Vehicle {
    String type;

    Vehicle(String type) {
        this.type = type;
    }
}

class Car extends Vehicle {
    int wheels;

    Car(int wheels) {
        super("Car");          
        this.wheels = wheels;
    }
}

public class CarTest {
    public static void main(String[] args) {
        Car car = new Car(4);
        System.out.println(car.type + " " + car.wheels); // Output: Car 4
    }
} 
