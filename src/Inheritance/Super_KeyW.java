package Inheritance;

class p {
	int i =10;
	int j = 20;
}

class q extends p{
	int i = 100;
	int j = 200;
	public void m1() {
		System.out.println(i+"\t"+j);
		System.out.println(super.i +"\t"+super.j);
	}
}
class R extends q{
	int i = 1000;
	int j = 2000;
	public void m2() {
		m1();
		System.out.println(i+"\t"+j);
		System.out.println(super.i+"\t"+super.j);
		
	}
}

public class Super_KeyW {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		R r = new R();
		r.m2();
		

	}

}
