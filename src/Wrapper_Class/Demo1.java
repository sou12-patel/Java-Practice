package Wrapper_Class;

public class Demo1 {
	public static void m1(int i) {
		System.out.println("m1(int i) : "+i);
	}
	public static void m1(Object o) {
		System.out.println("m1(Object o) :"+o);
	}
	
	public static void main(String[] args) {
         Integer i = 10;   
         m1(i);
	}

}
