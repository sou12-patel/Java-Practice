package Abstraction_using_class;
abstract class A1{
	abstract public void m1();
	abstract public void m2();
}
abstract class  B1 extends A1{
	public void m1() {
		System.out.println("m1()-B1");
	}
}
class C extends B1{
	public void m2() {
		System.out.print("m2()-C");
	}
}

public class Test1 {

	public static void main(String[] args) {
		A1 a = new C();
       a.m1();
       a.m2();
       }

}
