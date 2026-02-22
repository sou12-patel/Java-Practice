package Has_A_realationship;

// Association 

class Sim{
	String name;
	long num;
	public Sim(String name,long num) {
		this.name = name;
		this.num = num;
	}
	@Override
	public String toString() {
		return name+" "+num;
	}
}
 
class Phone{
	String name;
	int ram;
	int rom;
	String color;
  Sim s;
  public Phone (String name,int ram,int rom,String color) {
	  this.name = name;
	  this.ram = ram;
	  this.rom = rom;
	  this.color = color;
  }
  public void  insertSim(Sim s) {
	  this.s = s;
  }
  public void display() {
	  System.out.println("Mobile Name :"+name);
	  System.out.println("Mobile RAM :"+ram);
	  System.out.println("Mobile ROM :"+rom);
	  System.out.println("Mobie Color :"+color);
	  if(s!= null) System.out.println(s);
	  else System.out.println("No Sim Card");	  
  }
}

public class PhoneDriver {

	public static void main(String[] args) {
		Phone p1 = new Phone("Oppo",4,128,"white");
		p1.insertSim(new Sim("JIO",1234567890));
		p1.display();

	}

}
