package Call_to_this;

public class B {
       B(){
    	   this(10);
    	   System.out.println("B() Const");
       }
       B(int i){
    	   this(40,50);
    	   System.out.println("B(int i) Const"+i);
       }
       B(int i,int j){
    	   System.out.println("B(int i,int j) Const"+i+" "+j);
       }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new B();

	}

}
