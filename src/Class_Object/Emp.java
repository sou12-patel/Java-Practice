package Class_Object;

public class Emp {
	String name;
	int id;
	int age;
	
	public void display() {
		System.out.println(name+"\t"+id+"\t"+age);
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Emp e = new Emp();
		Emp e1 = new Emp();
		
		e.name = "Ram";
		e.id = 1;
		e.age = 25;
		
		e.display();
		e1.display();
		
		

	}

}
