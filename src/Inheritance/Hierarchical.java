package Inheritance;
class card{
	String name;
	int cardNum;
	String cvv;
	String exp;
}
class creditCard extends card{
	long limit;
	public void swipe() {
		System.out.println("Paid by using Credit Card");
	}

public void display() {
	System.out.print(name+" ");
	System.out.print(cardNum+" ");
	System.out.print(cvv+" ");
	System.out.print(exp+" ");
	System.out.println(limit);
}
}

class debitCard extends card{
	long bal;
	void Enter() {
		System.out.println("Enter the debitCard");
	}
	public void diplay() {
		System.out.print(name+" ");
		System.out.print(cardNum+" ");
		System.out.print(cvv+" ");
		System.out.print(exp+" ");
		System.out.println(bal);
	}
}


public class Hierarchical {
	public static void main(String [] args) {
		creditCard c = new creditCard();
		c.name = "icici-creditcard";
		c.cardNum = 12345;
		c.cvv = "s223";
		c.exp = "1234";
		c.limit = 1222230;
		c.swipe();
		c.display();
		
		debitCard d = new debitCard();
		d.name = "icici-creditcard";
		d.cardNum = 12345;
		d.cvv = "s223";
		d.exp = "1234";
		d.bal = 93993933;
		d.Enter();
		d.diplay();
		
		
	}

}
