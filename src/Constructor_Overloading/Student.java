package Constructor_Overloading;

public class Student {
    String name ;
    int age ;
    int id;
      Student(){}
      Student(String name){
    	  this.name = name;
      }
      Student(String name,int age){
    	  this.name = name;
    	  this.age = age;
      }
      Student(String name,int age,int id){
    	  this.name = name;
    	  this.age = age;
    	  this.id = id;
      }
      public void display() {
    	  System.out.println(name+"\t"+age+"\t"+id);
      }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s1 = new Student();
		Student s2 = new Student("Sem");
		Student s3 = new Student("Raju",20);
		Student s4 = new Student("Ram",25,4);
		s1.display();
		s2.display();
		s3.display();
		s4.display();
		

	}

}
