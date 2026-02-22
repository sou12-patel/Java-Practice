package Has_A_realationship;

//COMPOSITION 

class Engine {
	int cc;
	public Engine (int cc) {
		this.cc = cc;
	}
	@Override
	public String toString() {
		return cc+" ";
	}
}

class Car {
	String name;
	int carNum;
	String color;
	Engine e;
	public Car(String name,int carNum,String color,Engine e){
		this.name = name;
		this.carNum = carNum;
		this.color = color;
		this.e = e;
	}
	@Override
	public String toString() {
		return name+" "+carNum+" "+color+" "+e;
	}
}

public class carDriver {

	public static void main(String[] args) {
            Car c1 = new Car("BMW",1233,"Black",new Engine(1000));
            System.out.println(c1);
            c1.e.cc = 999;
            System.out.println(c1);
	}

}
