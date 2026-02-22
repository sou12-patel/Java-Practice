package SuperToCall;
class A4{
	A4(){
		System.out.println("A4() constructor - A4");
	}
	A4(int i){
		this();
		System.out.println("A4(int i) constructor - A4 : "+i);
	}
}
class B4 extends A4{
	B4(){
		this(10);
		System.out.println("B4() Constructor - B4");
	}
	B4(int i){
		System.out.println("B4(int i) Constructor  - B4 : "+i);
	}
}
class C4 extends B4{
	C4(){
		System.out.println("C4() Constructor - C4");
	}
	C4(int i){
		this();
		System.out.println("C4(int i) Constructor - C4 : "+ i);
	}
}

public class Test4 {
	public static void main(String [] args) {
		new C4(30);
	}

}
