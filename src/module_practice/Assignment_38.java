package module_practice;
// WAP to establish relationship between class and interface and the interface to another interface

interface Animal5 {  
    void makeSound();  
}
interface Pet2 extends Animal5 {  
    void play();  
}
class Dog5 implements Pet2 {  
    public void makeSound() {  
        System.out.println("Woof Woof!");  
    }  
    public void play() {  
        System.out.println("Playing fetch!");  
    }  
}
public class Assignment_38 {

	public static void main(String[] args) {
		Dog5 myDog = new Dog5();  
        myDog.makeSound();  
        myDog.play(); 
	}
}
