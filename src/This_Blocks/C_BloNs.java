package This_Blocks;

public class C_BloNs {
	int i ;
	static int j;
	{
		i = 10;
		j =40;
	}
	{
		i=50;
		j = 6;
	}

	public static void main(String[] args) {
		System.out.println(j);
		System.out.println("Main starts");
		C_BloNs c = new C_BloNs();
		System.out.println(c.i+" "+c.j);
		System.out.println("main ends");
	}
	{
		i = 200;
		j = 100;
	}

}
