package Abstraction_using_Interface;

interface Washable{
	
}
class Car implements Washable{
	
}
class Bike implements Washable{}
class Laptop{}
class Mobile{}

public class Washerman {
           public static void Wash(Object o) {
        	   if(o instanceof Washable)
        		   System.out.println(o.getClass().getSimpleName()+" is washed");
        	   else
        		   System.out.println(o.getClass().getSimpleName()+" Not Washed");
           }
	public static void main(String[] args) {
		Wash(new Car());
		Wash(new Bike());
		Wash(new Laptop());
		Wash(new Mobile());

	}

}
