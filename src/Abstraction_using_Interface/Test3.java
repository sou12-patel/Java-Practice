package Abstraction_using_Interface;

interface k0{
	default void m1() {
		System.out.println("m1()-r");
	}
}
interface r{
	public static void m1() {
		System.out.println("m1()-s");	
		}
}
class k implements k0,r{
     @Override 
     public void m1() {
    	 System.out.println("m1()-k");
     }
	
}

public class Test3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		k0 s1 = new k();
		s1.m1();
		r.m1();
		

	}

}
