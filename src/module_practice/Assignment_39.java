package module_practice;
// WAP to establish 80% abstraction
abstract class Vehicle {
    abstract void start(); // Abstract method (must be implemented by subclasses)   
    abstract void stop(); // Abstract method   
    void fuelUp() { // Concrete method (already implemented)
        System.out.println("Fueling up the vehicle...");
    }
}
class Car extends Vehicle {
    void start() {
        System.out.println("Car is starting with a key...");
    }
    void stop() {
        System.out.println("Car is stopping with brakes...");
    }
}
public class Assignment_39 {
	public static void main(String[] args) {
		 Vehicle myCar = new Car();
	        myCar.start();
	        myCar.fuelUp(); // Concrete method from abstract class
	        myCar.stop();
	}
}
