package Abstraction_using_Interface;
interface I{
	int i = 10;
	void m1();
}
class B implements I{
	@Override
	public void m1() {
		System.out.println("m1()-B");
	}
}

public class Demo {
	public static void main(String[] args) {
	    // I i1 = new I();	 CTE
		System.out.println(I.i);
		
		I i1 = new B();
		i1.m1();
	}

}
