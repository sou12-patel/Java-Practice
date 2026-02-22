package Downcasting;

class A2{
	int i =100;
}
class B2 extends A2{
	int j = 200;
}

public class Demo1 {
        public static Object n1() {
        	return new A2();
        }
        public static void n2(A2 a) {
        	System.out.println(a.i);
        	//System.out.println(a.j);
        	
        	B2 b = (B2) a;
        	System.out.println(b.i+"\t"+b.j);
        	
        	}
	public static void main(String[] args) {
		A2 a = (A2) n1();
		n2(new B2());
		

	}

}
