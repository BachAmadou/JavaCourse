package module_practice;

// WAP using implements Keyword

interface Animal{
	void makeSound();
}

class Cat implements Animal {

	@Override
	public void makeSound() {
		
		System.out.println("It is barking");		
	}	
}

public class Assignment_33 {

	public static void main(String[] args) {
		
		Cat getSound = new Cat();
		getSound.makeSound();
	}
}
