package Class_Object;

public class C {
	int i;
	static int j;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		C c = new C();
		C c1 = new C();
       c.i = 10;
       c.j = 50;
       System.out.print(c1.i+" "+c1.j);
	}

}
