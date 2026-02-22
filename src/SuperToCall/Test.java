package SuperToCall;

class A{
	A(int i){
		System.out.println("A(int i) const-A : "+i);
	}
}
class B extends A{
	B(int i){
		super(100);
		System.out.println("B(int i) const_B : "+i);
	}
}

public class Test {

	public static void main(String[] args) {
		new B(20);

	}

}
