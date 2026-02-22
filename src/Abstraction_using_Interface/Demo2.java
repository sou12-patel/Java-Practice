package Abstraction_using_Interface;
interface I0 {
	void m1();
}
interface I9{
	void m1();
}
class B0 implements I0,I9{
	@Override
	public void m1() {
		System.out.println("m1()-B0");
	}
}

public class Demo2 {

	public static void main(String[] args) {
		I0 i = new B0();
		i.m1();
		
		I9 i1 = new B0();
		i1.m1();

	}

}
