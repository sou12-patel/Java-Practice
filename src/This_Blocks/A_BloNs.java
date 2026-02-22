package This_Blocks;

public class A_BloNs {
	{
		System.out.println("Non-static block 1");
	}
	{
		System.out.println("Non-static block 2");
	}

	public static void main(String[] args) {
		System.out.println("Main is executed");
		new A_BloNs();
		new A_BloNs();
		System.out.println("Main ends");
	}
	{
		System.out.println("Non-static block 3");
	}

}
