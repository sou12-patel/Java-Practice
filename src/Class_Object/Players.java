package Class_Object;

public class Players {
	String name;
	int id;
	int age;
	static String team;
	
	public void display() {
	System.out.println(name+"\t"+id+"\t"+age+"\t"+team);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Players p = new Players();
		Players p1 = new Players();
		Players p2 = new Players();
		p.name = "virat";
		p.id = 18;
		p.age = 37;
		p.team = "India";
		
		p1.name = "Hitman";
		p1.id = 45;
		p1.age = 38;
		
		p2.name = "Thala";
		p2.id = 7;
		p2.age = 44;
		
		p.display();
		p1.display();
		p2.display();

	}

}
