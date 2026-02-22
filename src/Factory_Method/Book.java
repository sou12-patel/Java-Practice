package Factory_Method;

import java.util.Scanner;

public class Book {
	  String name;
	  String author;
	  double price;
	  public static Book getBook() {
		  Scanner sc = new Scanner(System.in);
		  System.out.print("Enter the book details : ");
		  Book b = new Book();
		  b.name = sc.next();
		  b.author = sc.next();
		  b.price = sc.nextDouble();
		  return b;
	  }
	  public void display() {
		  System.out.println("Book name is : "+name);
		  System.out.println("Book author is : "+author);
		  System.out.println("Book price is : "+price);
	  }

	public static void main(String[] args) {
		Book b1 = getBook();
		b1.display();
		
		

	}

}
