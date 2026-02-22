package Downcasting;

class A {
	public void m1() {
		System.out.println("m1() - A");
	}
}

class B extends A{
	@Override
	public void m1() {
		System.out.println("m1() - B");
	}
	public void m2() {
		System.out.println("m2() - B");
	}
}

class C extends B{
	@Override
	public void m1() {
		System.out.println("m1() - C");
	}
	@Override
	public void m2() {
		System.out.println("m2() - C");
	}
	public void m3() {
		System.out.println("m3() - C");
	}

}

public class Test {

	public static void main(String[] args) {
		A a = new B();
		a.m1();
		//a.m2(); CTE
		
		B b = (B)a; // downcasting
		b.m1(); // 
		b.m2();
		
		B b1 = new C();
		b1.m1();
		b1.m2();
		//b1.m3(); CTE
		
		C c1 = (C)b1;
		c1.m1();
		c1.m2();
		c1.m3();
	
		

	}

}
