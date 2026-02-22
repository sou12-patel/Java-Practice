package Binding;

class A1{}
class B1 extends A1{}
class C {
	public void m1(A1 a) {
		System.out.println("m1(A1 a)-C");
	}
	public void m1(B1 a) {
		System.out.println("m1(B1 b)-C");
	}
}
class D extends C{
	@Override
	public void m1(A1 a) {
		System.out.println("m1(A1 a)-D");
	}
	@Override
	public void m1(B1 b) {
		System.out.println("m1(B b)-D");
	}
}

public class Test1 {
	public static void main(String [] args) {
		A1 a = new B1();
		C c = new D();
		c.m1(a);
	}

}
