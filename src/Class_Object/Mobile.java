package Class_Object;

public class Mobile {
	static String com;
	String name;
	String col;
	
	public void display() {
		System.out.println(com+"\t"+name+"\t"+col);
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Mobile m = new Mobile();
		Mobile m1 = new Mobile();
		Mobile m2 =  new Mobile();
		
		m.com = "Iphone";
		m.name = "Iphone 14";
		m.col = "Black";
		
		m1.name = "Iphone 15";
		m1.col = "White";
		
		m2.name = "Iphone 17";
		m2.col = "Orange";
		
		m.display();
		m1.display();
		m2.display();

	}

}
