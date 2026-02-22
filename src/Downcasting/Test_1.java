package Downcasting;

class Animal1{
	public void eat(){
		System.out.println("Animal Eat");
		}
}
class Dog1 extends Animal1{
	@Override
	public void eat() {
		System.out.println("Dog Eat");
	}
	public void bark() {
		System.out.println("Dog Bark");
	}
}
class BabyDog1 extends Dog1{
	@Override
	public void eat() {
		System.out.println("BabyDog Eat");
	}
	@Override
	public void bark() {
		System.out.println("BabyDog bark");
	}
	public void weep() {
		System.out.println("BabyDog Weeping.......");
	}
}
class Cat1 extends Animal1{
	@Override
	public void eat() {
		System.out.println("Cat is eat");
	}
}

public class Test_1 {

	public static void main(String[] args) {
		Animal1 a = new Dog1();
		  a.eat();// Dog Eat
		  Dog1 d = (Dog1)a;
		  d.eat();// Dog Eat
		  d.bark();// Dog bark
		  
		 // BabyDog1 b = (BabyDog1)a;//CCE
		  
		  Animal1 a1 = new BabyDog1(); //upcasting BabyDog to Animal
		  a1.eat(); // BabyDog
		  
		  Dog1 d1 = (Dog1)a1;   // Downcasting Animal to Dog
		  d1.eat(); // BabyDog
		  d1.bark();// BabyDog
		  //d1.weep();//  CTE
		  
		  BabyDog1 b1 = (BabyDog1)d1; // Downcasting Dog to BabyDog
		  
		  BabyDog1 b2 = (BabyDog1)a1; // Downcasting Animal to BabyDog
		  b1.eat(); // BabyDog
		  b1.bark(); // BabyDog
		  b1.weep(); //BabyDog
		  

	}

}
