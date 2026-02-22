package SuperToCall;

class phone{
	String name;
	int num;
	String col;
	phone(String name,int num,String col){
		this.name = name;
		this.num = num;
		this.col = col;
	}
}
class SmartPhone extends phone{
	int ram;
	int rom;
	int pix;
	SmartPhone(String name,int num,String col,int ram,int rom,int pix){
		super(name,num,col);
		this.ram = ram;
		this.rom = rom;
		this.pix = pix;
	}
	void display() {
		System.out.print(name+" "+num+" "+col+" "+ram+" "+rom+" "+pix);
	}
}

public class MobileDriver {

	public static void main(String[] args) {
		SmartPhone s = new SmartPhone("Samsung",4939339,"White",8,256,50);
        s.display();
	}

}
