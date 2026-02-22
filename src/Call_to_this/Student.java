package Call_to_this;

public class Student {
         String name;
         int age;
         int id;
         int mobile;
         Student(){}
         Student(String name){
        	 this();
        	 this.name = name;
         }
         Student(String name,int age){
        	 this(name);
        	 this.age = age;
         }
         Student(String name,int age,int id){
        	 this(name,age);
        	 this.id=id;
         }
         Student(String name,int age,int id,int mobile){
        	 this(name,age,id);
        	 this.mobile = mobile;
         }
         public void display() {
        	 System.out.println("Student name : "+name);
        	 System.out.println("Student age : "+age);
        	 System.out.println("Student id : "+id);
        	 System.out.println("Student mobile : "+mobile);
         }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s1 = new Student("Ayush",25,1,422344323);
		s1.display();
		Student s2 = new Student("ram");
		s2.display();

	}

}
