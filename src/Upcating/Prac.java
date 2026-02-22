package Upcating;

class A{
	public void m1() {
		System.out.println("m1() - A");
	}
}
class B extends A{
	public void m2() {
		System.out.println("m2() - B");
	}
	
}

public class Prac {

	public static void main(String[] args) {
		A a = new B();
		a.m1();
	    //a.m2(); CTE
	   //B b = new A();	CTE
	}

}
