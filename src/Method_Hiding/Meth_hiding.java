package Method_Hiding;

class A {
	public static void m1() {
		System.out.println("m1()-A");
	}
}

class B extends A {
	public static void m1() {
		System.out.println("m2()-B");
	}
}

public class Meth_hiding {

	public static void main(String[] args) {
		A.m1();
		B.m1();

	}

}
