package Object_Class_Methods;

// Equal Method and toString

public class Mobile {
	String name;
	int ram;
	int rom;
	String color;
	public Mobile(String name,int ram,int rom,String color) {
		this.name = name;
		this.ram = ram;
		this.rom = rom;
		this.color = color;
	}
	@Override
	public String toString() {
		return name+" "+ram+" "+rom+" "+color;
	}
	@Override
	public boolean equals(Object o) {
		Mobile m = (Mobile) o;
		return this.name.equals(m.name) && 
				this.ram == m.ram &&
				this.rom == m.rom && 
				this.color.equals(m.color);
	}
	public static void main(String[] args) {
		Mobile m1 = new Mobile("a",4,128,"black");
		Mobile m2 = new Mobile("a",4,128,"black");
		System.out.println(m1.equals(m2));
		
	}

}
