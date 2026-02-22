package Abstraction_using_Interface;
interface s{
	default void m1() {
		System.out.println("m1()-s");
	}
}
interface s1{
	default void m1() {
		System.out.println("m1-s1");
	}
}
abstract class s2{
	public void m1() {
		System.out.println("m1-s2");
	}
}
class S3 extends s2 implements s,s1{
	@Override
	public void m1() {
		super.m1();
		s.super.m1();
		s1.super.m1();
		System.out.println("m1()-S3");
	}
}

public class Demo3 {
	public static void main(String [] args) {
		new S3().m1();
	}

}
