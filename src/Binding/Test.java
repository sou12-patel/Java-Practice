package Binding;

class A{
	static int i=10;
	int j=20;
	public static void m1() {
		System.out.println("Static m1-A");
	}
	public void m2() {
		System.out.println("m2-A");
	}
}
class B extends A{
	static int i = 30;
	int j = 40;
	public static void m1() {
		System.out.println("Static m1 - B");
	}
	public void m2() {
		System.out.println("m2-B");
	}
}

public class Test {

	public static void main(String[] args) {
	    A a = new B();
	    System.out.println(a.i);
	    System.out.println(a.j);
	    a.m1();
	    a.m2();
	}

}
