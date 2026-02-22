package Class_Object;

public class Student {
	String name ;
	int id;
	int age;
	 
  public void display() {
	  Student s = new Student();
	  System.out.println(s.name+"\t"+s.id+"\t"+s.age);
	  System.out.println(name+"\t"+id+"\t"+age);
  }

	public static void main(String[] args) {
         Student s = new Student();		
         s.name = "rohit";
         s.id = 1;
         s.age = 24;
         s.display();

	}

}
