package Binding;

class Animal {
	void sound() {
		System.out.println("Animal Sound");
	}
}

class Dog extends Animal {
	@Override
	protected void sound() {
		System.out.println("Bow Bow......");
	}

	public void eat() {
		System.out.println("Dog eat");
	}
}

class cat extends Animal {
	@Override
	public void sound() {
		System.out.println("Meow Meow......");
	}
}

class Babydog extends Dog {
	@Override
	public void eat() {
		System.out.println("Drinking....");
	}
}

public class Animal_Driver {

	public static void main(String[] args) {
		Animal a = new Dog();
		a.sound();
		// a.eat();

		Dog d = new Babydog();
		d.eat();
		d.sound();

	}

}
