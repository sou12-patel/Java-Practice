package Upcating;
class A1{}
class B1 extends A1{}
class C extends B1{}
class D extends A1{}

public class Test {
	public static  void m1(D d) {
		System.out.println("m1 is executed");
	}
	public static void m2(A1 a) {
		System.out.println("m2 is executed");
	}

	public static void main(String[] args) {
		m1(new D());
	   //m1(new C()); CTE
	   m2(new B1());
	   m2(new C());
	   m2(new D());
	   m2(new A1());
	  

	}

}
