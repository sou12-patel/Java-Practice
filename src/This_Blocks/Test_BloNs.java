package This_Blocks;

public class Test_BloNs {
	  static {
		  new Test_BloNs();
		  System.out.println("static block 1");
	  }
	  {
		  System.out.println("Non-Static block 1");
	  }

	public static void main(String[] args) {
		System.out.println("Main starts");
		new Test_BloNs();
		System.out.println("Main ends");
		
	}
	static {
		
		System.out.println("Static block 2");
	}
	{
		System.out.println("Non-static block 2");
	}

}
