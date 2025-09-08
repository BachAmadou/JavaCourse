package module_practice;
// WAP to establish class type casting
class Animal4 {
    void makeSound() {
        System.out.println("Animal makes a sound.");
    }
}
class Dog2 extends Animal4 {
    void makeSound() {
        System.out.println("Woof Woof!");
    }
    void fetch() {
        System.out.println("Dog is fetching a ball!");
    }
}
public class Assignment_36 {
	public static void main(String[] args) {
        // Upcasting (Implicit)
        Animal4 myAnimal = new Dog2(); // Dog is treated as Animal
        myAnimal.makeSound(); // Calls overridden method from Dog
        
        // Downcasting (Explicit)
        Dog2 myDog = (Dog2) myAnimal; // Casting back to Dog
        myDog.fetch(); // Calls Dog-specific method
    }
}











