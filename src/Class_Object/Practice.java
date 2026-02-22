package Class_Object;

import java.util.Scanner;

public class Practice {
	String name;
	int id;
	int age;
	
	public static Practice m1() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the employe details");
		Practice p = new Practice();
		p.name = sc.nextLine();
		p.id = sc.nextInt();
		p.age = sc.nextInt();
		return p;
	}
	public void display() {
		System.out.println(name+"\n"+id+"\n"+age);
	}
	 
	public static void main(String[] args) {
		Practice p = m1();
		p.display();
	
		
		 
	
}
}
