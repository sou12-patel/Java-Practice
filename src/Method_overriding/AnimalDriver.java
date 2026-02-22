package Method_overriding;

class Animal{
	public void Sound() {
		System.out.println("Animal Sound");
	}
}
class Dog extends Animal{
	@Override
	public void Sound() {
		System.out.println("Dog Sound");
	}
}
class Cat extends Animal{
	@Override
	public void Sound() {
		System.out.println("Cat Sound");
	}
}

public class AnimalDriver {

	public static void main(String[] args) {
		Animal a = new Animal();
		a.Sound();
		Dog d = new Dog();
		d.Sound();
		Cat c = new Cat();
		c.Sound();
		

	}

}
