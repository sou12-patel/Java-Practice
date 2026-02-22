package Inheritance;

class x{
	int i = 10;
	int j = 20;
	public void m1() {
		System.out.println(i+"\t"+j);
	}
}
class B1 extends x{
	public void m2() {
		i = 100;
		j= 200;
	}
}

public class Test1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		x a = new x();
        a.m1();
        B1 b = new B1();
        b.m2();
        a.m1();
        b.m1();
	}

}
