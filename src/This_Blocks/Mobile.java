package This_Blocks;

public class Mobile {
	String name ;
	int ram;
	int rom;
	String col;
	
	public void AddMobile(String name,int ram,int rom,String col) {
		this.name = name;
		this.ram = ram;
		this.rom = rom;
		this.col = col;
	}
	public void display() {
		System.out.println(name+"\t"+ram+"\t"+rom+"\t"+col);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Mobile m = new Mobile();
		m.AddMobile("Samsung", 8, 256, "white");
		m.display();
		
		

	}

}
