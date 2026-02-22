package Object_Class_Methods;

public class To_String1 {
	String name;
	int age;
	int id;
	

	public To_String1(String name, int age, int id) {
		this.name = name;
		this.age = age;
		this.id = id;
	}
	@Override
	public String toString() {
		return name+" "+age+" "+id;
	}


	public static void main(String[] args) {
		To_String1 t = new To_String1("A",20,1);
		System.out.println(t);
  
	}

}
