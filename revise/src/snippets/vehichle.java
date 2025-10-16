package snippets;

class motors {
    String type;

    motors(String type) {
        this.type = type;
    }
}

class truck extends motors {
    int wheels;

    truck(String type, int wheels) {
        super(type);           // ✅ Call Vehicle constructor
        this.wheels = wheels;
    }
}

public class vehichle {
    public static void main(String[] args) {
        // ✅ Creating a Vehicle object directly
        Vehicle v = new Vehicle("Truck");
        System.out.println("Vehicle type: " + v.type);

        // ✅ Creating a Car object (which is a Vehicle)
//        truck car = new truck("Sedan", 4);
//        System.out.println("Car type: " + car.type + ", Wheels: " + car.wheels);
    }
} 