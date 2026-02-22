package SuperToCall;

class A5 {
	A5(int i) {
		System.out.println("A5(int i) Const - A5 : " + i);
	}
}

class B5 extends A5 {
	B5(int i) {
		super(i);
		System.out.println("B5(int i) Const - B5 : " + i);
	}
}

class C5 extends B5 {
	C5() {
		super(20);
	}

}

public class Test5 {

	public static void main(String[] args) {
		new C5();

	}

}
