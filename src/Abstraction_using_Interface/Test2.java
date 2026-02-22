package Abstraction_using_Interface;
interface I10{
	void m1();
	default void m2() {
		System.out.println("m2()-I10");
		m4();
		}
	public static void m3() {
		System.out.println("m3()-I10");
	}
	private void m4() {
		System.out.println("m4()-I10");
	}
}

class Q implements I10{
	@Override 
	public void m1() {
		System.out.println("m1()-Q");
	}
}
public class Test2 {

	public static void main(String[] args) {
		I10 i = new Q();
		i.m1();
		i.m2();
		I10.m3();
		

	}

}
