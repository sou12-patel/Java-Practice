package Abstraction_using_Interface;

interface I1{
	void m1();
}
interface I2 extends I1{
	void m2();
}
abstract class B1 implements I2{
	@Override
	public void m1() {
		System.out.println("m1()-B");
	}
}
class C extends B1{
	@Override
	public void m2() {
		System.out.println("m2()-C");
	}
}

public class Demo1 {

	public static void main(String[] args) {
		//I1 i1 = new B(); CTE
		I1 i1 = new C();
		i1.m1();
		//i1.m2(); CTE
		
		I2 i2 = new C();
		i2.m1();
		i2.m2();
		

	}

}
