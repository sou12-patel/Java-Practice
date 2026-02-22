package Abstraction_using_class;
abstract class A6{
	abstract public void m1();
}
class B6 extends A6{
	@Override
	public void m1() {
		System.out.println("m1()-B6");
	}
	public void m2() {
		System.out.println("m2()-B6");
	}
}

public class Test2 {

	public static void main(String[] args) {
		A6 a = new B6();
		a.m1();
		//a.m2(); CTE
		
		B6 b = (B6) a;
		b.m1();
		b.m2();
		

	}

}
