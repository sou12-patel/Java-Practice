package Class_Object;

public class Circle {
	int radious;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Circle c1 = new Circle();
		Circle c2 = c1;
		c1.radious = 10;
		System.out.println(c2.radious);
		c2.radious = 100;
		System.out.println(c1.radious);

	}

}
