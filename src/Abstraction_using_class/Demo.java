package Abstraction_using_class;
abstract class A{
	abstract public void m1();
}
class B extends A{
	public void m1() {
		System.out.println("m1()-B");
	}
}

public class Demo {

	public static void main(String[] args) {
		//A a = new A(); CTE
		A a = new B();
		a.m1();	
	}

}
