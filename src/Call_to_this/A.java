package Call_to_this;

public class A {
	A(){
		System.out.println("A() Const");
	}
	A(int i){
		this(i,i);
		System.out.println("A(int i)"+i);
	}
	A(int i,int j){
		this();
		System.out.println("A(int i,int j)"+i+" "+j);
	}

	public static void main(String[] args) {
		new A(10);

	}

}
