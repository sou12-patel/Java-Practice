package Inheritance;

class A{
	int i =10;
	public void m1() {
		System.out.println("m1()-A "+i);
	}
}
class B extends A{
	int j = 20;
	public void m2() {
		System.out.println("m2()-B "+j);
	}
}

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		A a = new A();
		System.out.println(a.i);
		//System.out.println(a.j); CTE
		a.m1();
		//a.m2(); CTE
		
		B b = new B();
		System.out.println(b.i+" "+b.j);
		b.m1();
		b.m2();

	}

}
