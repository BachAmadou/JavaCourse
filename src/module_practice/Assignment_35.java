package module_practice;

// WAP for multiple inheritance

interface Animal3 {
	void makeSound();
}

interface Pet {
	void play();
}

class BullDog implements Animal3, Pet {
	public void play() {
		System.out.println("the pet is playing");
	}

	public void makeSound() {
		System.out.println("the dog is barking");
	}
}

public class Assignment_35 {
	public static void main(String[] args) {
		BullDog getPet = new BullDog();
		getPet.play();
		getPet.makeSound();
	}
}
