package Abstraction_using_class;
abstract class Shape{
	String color;
	public Shape(String color) {
		this.color = color;
	}
   abstract	public void getArea();
   abstract public void display();
}
class Rectangle extends Shape{
	int breadth;
	int length;
	public Rectangle(String color,int breadth,int length) {
		super(color);
		this.breadth = breadth;
		this.length = length;
	}
	@Override
	public void getArea() {
		System.out.println(length*breadth);
	}
	@Override
	public void display() {
		System.out.println("Length :"+length);
		System.out.println("Breadtg :"+breadth);
		System.out.println("Color :"+color);
	}
}

class Circle extends Shape{
	int radius;
	public Circle(String color,int radius) {
		super(color);
		this.radius = radius;
	}
	@Override 
	public void getArea() {
		System.out.println(3.14*(radius*radius));
	}
	@Override 
	public void display() {
		System.out.println("Radius :"+radius);
		System.out.println("Color :"+color);
	}
}
public class ShapeDriver {

	public static void main(String[] args) {
		Shape s;
		s = new Rectangle("Black",10,20);
		s.getArea();
		s.display();
		System.out.println("------------------------------------");
		s= new Circle("White",10);
		s.getArea();
		s.display();
		

	}

}
