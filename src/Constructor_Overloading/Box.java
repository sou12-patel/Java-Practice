package Constructor_Overloading;

public class Box {
	int length;
	int breadth;
	int height;
	Box(int i){
		length = i;
		breadth = i;
		height = i;
	}
	Box(int length,int breadth,int height){
		this.length = length;
		this.breadth = breadth;
		this.height = height;
	}
	public void display() {
		System.out.println("length :"+ length+ "\t"+"breadth :" +breadth +"\t"+" height :"+height);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Box b = new Box(10);
		Box b1 = new Box(10,20,30);
		Box b2 = new Box(20,40,60);
		b.display();
		b1.display();
		b2.display();
		

	}

}
