package Class_Object;

public class A1 {
	static int i;
	int j;
	public void m1() {
		i++;
		j++;
	}

	public static void main(String[] args) {
		A1 a = new A1();
		A1 a1 = new A1();
		A1 a2 = new A1();
		
		a.m1();
		a1.m1();
		a2.m1();
		System.out.println(a.i+"\t"+a.j);
		System.out.println(a1.i+"\t"+a1.j);
		System.out.println(a2.i+"\t"+a2.j);

	}

}
