package Abstraction_using_Interface;

interface I4{
	void m1();
}
interface I5{
	void m2();
}
abstract class A6{
	public void m1() {
		System.out.println("m1()-A6");
	}
	abstract void m3();
}
class D extends A6 implements I4,I5{
	@Override
	public void m2() {
		System.out.println("m2()-D");
	}
	@Override
	public void m3() {
		System.out.println("m3()-D");
	}
}

public class Test1 {

	public static void main(String[] args) {
		I4 i = new D();
		i.m1();
		System.out.println("-----------------------------");
		I5 i1 = new D();
		i1.m2();
		System.out.println("-------------------------------");
		A6 a = new D();
		a.m1();
		a.m3();
		System.out.println("------------------------------");
		D d = (D) a;
		d.m1();
		d.m2();
		d.m3();

	}

}
