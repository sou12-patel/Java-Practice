package Downcasting;

public class Test_2 {

	public static void main(String[] args) {
		Animal1 a = new Dog1();
		System.out.println(a instanceof Animal1);
		System.out.println(a instanceof Dog1);
		System.out.println(a instanceof Cat1);
		System.out.println(a instanceof BabyDog1 );
		System.out.println("---------------------------------------");
		a = new BabyDog1();
		System.out.println(a instanceof Animal1);
		System.out.println(a instanceof Dog1);
		System.out.println(a instanceof BabyDog1);
		System.out.println(a instanceof Cat1);
		System.out.println("---------------------------------------");
		a = new Cat1();
		System.out.println(a instanceof Animal1);
		System.out.println(a instanceof Dog1);
		System.out.println(a instanceof BabyDog1);
		System.out.println(a instanceof Cat1);
		System.out.println("---------------------------------------");

	}

}
