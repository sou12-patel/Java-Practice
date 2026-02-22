package Upcating;

class OLA {}
class Bike extends OLA{}
class Car extends OLA{}
class Minicar extends Car{}
class Auto extends OLA{}

public class App_Driver {

	public static void main(String[] args) {
		Bike b = new Bike();
		// b = new Car();  CTE
		
		OLA O ;
		O = new Bike();
		O = new Car();
		O = new Minicar();
		O = new Auto();
		
	}

}
