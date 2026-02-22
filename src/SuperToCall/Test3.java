package SuperToCall;

class A3{
	{
		System.out.println("Non-Static block 1 - A3");
	}
	{
		System.out.println("Non-Static Block 2 - A3");
	}
}
class B3 extends A3{
	{
		System.out.println("Non-Static Block 1 - B3");
	}
	{
		System.out.println("Non-Static Block 2 - B3");
	}
	
}

public class Test3 {

	public static void main(String[] args) {
		new B3();

	}

}
