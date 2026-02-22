package Class_Object;

public class Emp1 {
	String name;
	int id;
	int age;
	
	public void AddEmp(String n,int i,int a) {
		name = n;
		id = i;
		age = a;
	}
	
	public void display() {
		System.out.println(name+"\t"+id+"\t"+age);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Emp1 e = new Emp1();
		Emp1 e1 = new Emp1();
		e.AddEmp("Surya",1, 20);
		e1.AddEmp("Ram", 2, 23);
		e.display();
		e1.display();
		

	}

}
