package Wrapper_Class;

public class Demo {
	public static Integer m1() {
		return 20;
	}
	public static void m1(int n) {
		System.out.println(n);
	}

	public static void main(String[] args) {
		m1(new Integer(10));
	    System.out.println(m1());

}
}