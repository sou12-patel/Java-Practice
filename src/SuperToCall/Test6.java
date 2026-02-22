package SuperToCall;
class A6{
	static {
		System.out.println("Static block - A6");
	}
	{
		System.out.println("Non Static block - A6");
	}
	A6(){
		System.out.println("A6() Constructor");
	}
}
class B6 extends A6{
	static{
		System.out.println("Static block - B6");
	}
	{
		System.out.println("Non static Block - B6");
	}
	B6(){
		System.out.println("B6() Constructor");
	}
	
}

public class Test6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new B6();

	}

}
