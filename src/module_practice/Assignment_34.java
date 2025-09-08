package module_practice;

//  Write a program to Achieve 50% abstraction

abstract class Animal2{
	
	abstract void makeSound();
	
	void animalType() {
		System.out.println("this is an animal");
	}
}

class Dog extends Animal2{
	void makeSound() {
		System.out.println("Barking");
	}
}

public class Assignment_34 {

	public static void main(String[] args) {
		Animal2 getAnimal = new Dog();
		getAnimal.animalType();
	}
}
