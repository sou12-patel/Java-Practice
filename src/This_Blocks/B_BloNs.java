package This_Blocks;

public class B_BloNs {
	int i;
	int j;
	{
		i = 10;
		j= 20;
	}
	{
		i = 30;
	}
	

	public static void main(String[] args) {
		System.out.println("Main is executed");
		B_BloNs b = new B_BloNs();
		B_BloNs b1 = new B_BloNs();
		b1.i = 40;
		System.out.println(b.i+" "+b.j);
		System.out.println(b1.i+" "+b1.j);
		System.out.println("Main ends");

	}
	{
		i = 50;
		j = 60;
	}

}
