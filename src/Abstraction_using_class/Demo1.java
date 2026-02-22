package Abstraction_using_class;
abstract class A5{
	A5(){
		System.out.println("A5()-Const");
	}
}
abstract class B5 extends A5{
	
}
class C5 extends B5{}

public class Demo1 {

	public static void main(String[] args) {
		//A5 a = new B5() ; CTE
		B5 b = new C5(); 
		

	}

}
