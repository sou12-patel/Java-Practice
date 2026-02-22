package This_Blocks;

public class Rectangle {
	int length;
	int breadth;
	
	public void Initial(int length,int breadth) {
		this.length =length;
		this.breadth = breadth;
	}
	public void area() {
		System.out.println("Area of : "+length*breadth);
	}
	public void parimeter() {
		int res = 2*(length+breadth);
		System.out.println("Parimeter is : "+res);
	}
	public void display() {
		System.out.println("length : "+length);
		System.out.println("breadth : "+breadth);
	}

	public static void main(String[] args) {
		Rectangle r = new Rectangle();
		r.Initial(10, 20);
		r.display();
		r.area();
		r.parimeter();

	}

}
