package Inheritance;

class Animal{
	  public void eat() {
		  System.out.println("Animal Eat");
	  }
}
class Dog extends Animal{
	public void bark() {
		System.out.println("Dog Bark");
	}
}
class BabyDog extends Dog{
	public void weep() {
		System.out.println("BabyDog is weeping");
	}
}

public class AnimalDriver {

	public static void main(String[] args) {
		Animal a = new Animal();
		a.eat();
		//a.bark(); CTE
		//a.weep(); CTE
		
		Dog d = new Dog();
         d.eat();
         d.bark();
         //d.weep(); CTE
         
        BabyDog b1 = new BabyDog();
        b1.eat();
        b1.bark();
        b1.weep();

	}

}
