package Upcating;

class Animal{
	public void eat() {
		System.out.println("Animal - eat");
	}
}
class Dog extends Animal{
	public void bark() {
		System.out.println("Dog is Barking");
	}
}
class BabyDog extends Dog{
	public void weep(){
		System.out.println("Weaping.....");
	}
}

public class Animal_Driver {

	public static void main(String[] args) {
		Animal a = new Dog();
		a.eat();
		//a.bark();  CTE
		//a.weep();  CTE
		
		Dog d = new BabyDog();
		d.eat();
		d.bark();
		//d.weep();  CTE
		

	}

}
