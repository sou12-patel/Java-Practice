package SuperToCall;

class A2{
	A2(){
		System.out.println("A2() Const - A2");
	}
}
class B2 extends A2{}
class C2 extends B2{
	C2(){
		System.out.println("C2() Const - C2");
	}
}
class D2 extends C2{}

public class Test2 {

	public static void main(String[] args) {
		new D2();

	}

}
