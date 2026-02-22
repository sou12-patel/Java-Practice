package Downcasting;

class A1{}
class B1 extends A1{}

public class Demo {
	public static A1 get() {
		return new B1();
	}

	public static void main(String[] args) {
		//B1 b = get();
		B1 b = (B1) get();
	}

}
