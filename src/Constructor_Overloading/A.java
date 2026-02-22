package Constructor_Overloading;

public class A {
	      A(){
	    	  System.out.println("A() is executed");
	      }
	      A(int i){
	    	  System.out.println("single int parameter is executed");
	      }
	      A(int i ,int j){
	    	  System.out.println("A(int i,int j) is executed");
	      }
	      A(double d){
	    	  System.out.println("Duble Data type is executed");
	      }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new A();
		new A(4);
		new A(6.0);
		new A(2,3);
		

	}

}
