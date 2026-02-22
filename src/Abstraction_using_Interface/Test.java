package Abstraction_using_Interface;

interface I7{
	void m1();
}
interface I6{
	void m2();
}
abstract class A1{
	abstract void m3();
}
class B5 extends A1 implements I7,I6{
	@Override
	public void m1() {
		System.out.println("m1()-B1");
	}
	@Override
	public void m2() {
		System.out.println("m2()-B1");
	}
	@Override
	void m3() {
		System.out.println("m3()-B1");
	}
}

public class Test {

	public static void main(String[] args) {
            I7 i = new B5();
            i.m1();
        System.out.println("-----------------------------");    
            I6 i1 = new B5();
            i1.m2();
       System.out.println("------------------------------");     
            A1 a = new B5();
            a.m3();
       System.out.println("------------------------------");     
            B5 b = (B5)a;
            b.m1();
            b.m2();
            b.m3();
	}

}
