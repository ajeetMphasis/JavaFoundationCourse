package demo.util;

/*
 * Create a base class Animal with a method makeSound(). Create subclasses Dog and Cat that override the makeSound() method 
 	to print different sounds. 

 default sound - "some sound" 

 Dog sound - "Bark" 

 Cat sound - "Meow" 
 */

class Animal{
	void makeSound() {
		System.out.println("Some Sound");
	}
}

class Dog extends Animal{
	@Override
	void makeSound() {
		System.out.println("Bark");
	}
}

class Cat extends Animal{
	@Override
	void makeSound() {
		System.out.println("Meow");
	}
}

public class Problem15 {

	public static void main(String[] args) {
		
		Animal anm=new Animal();
		Animal dog1=new Dog();
		Animal cat1=new Cat();
		
		anm.makeSound();
		dog1.makeSound();
		cat1.makeSound();

	}

}
