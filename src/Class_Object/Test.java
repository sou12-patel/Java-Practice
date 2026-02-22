package Class_Object;

public class Test {
	static int i;
	int j;
	
	public static void m1(Test t) {
		System.out.println(i);
		//System.out.println(j); CTE
		System.out.println(t.j);
	}
	public void m2() {
		System.out.println(i);
		System.out.println(j);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Test t = new Test();
		t.i = 10;
		t.j = 30; 
		Test.m1(t);
		t.m2();

	}

}
