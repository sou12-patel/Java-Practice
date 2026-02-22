package SuperToCall;

class A1{
	A1(){
		System.out.println("A() const_A");
	}
}
class B1 extends A1{
	B1(){
		System.out.println("B() const-B");
	}
}
class C extends B1{
	C(){
		System.out.println("C() const-C");
	}
}


public class Test1 {

	public static void main(String[] args) {
		
        new C();
	}

}
