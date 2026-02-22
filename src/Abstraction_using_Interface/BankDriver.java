package Abstraction_using_Interface;

import java.util.Scanner;

interface Bank{
	int rateOfInt();
	default void CreditCard() {
		System.out.println("No-CreditCard");
	}
	public static void IFSC(Bank b) {
		System.out.println(b.getClass().getSimpleName()+"IFSC Code ");
	}
	private void BankInfo() {
		System.out.println("RBI-Info");
	}
}

class SBI implements Bank{
	@Override
	public int rateOfInt() {
		return 10;
	}
	@Override
	public void CreditCard() {
		System.out.println("SBI-CreditCard");
	}
	public void yono(){
		System.out.println("SBI-Yono");
	}
}

class ICICI implements Bank{
	@Override
	public int rateOfInt() {
		return 11;
	}
	@Override
	public void CreditCard() {
		System.out.println("ICICI-CreditCard");
	}
	public void Imobile() {
		System.out.println("I-Mob ICICI");
	}
}

class Axis implements Bank{
	@Override
	public int rateOfInt() {
		return 9;
	}
	public void MyAxis() {
		System.out.println("Axis-My");
	}
	
}

public class BankDriver {
	public static Bank CreateBank() {
		Scanner s = new Scanner(System.in);
		System.out.println("1.SBI \n 2.ICICI\n 3.Axis \n 4.None");
		int n = s.nextInt();
		if(n==1) return new SBI();
		else if(n==2) return new ICICI();
		else if(n==3) return new Axis();
		else {
			System.out.println("Invalid Input");
			return null;
		}
		
	}
	public static void User(Bank b) {
		if(b==null) {
			System.out.println("Invalid Bank Choise,Cannot Proceed...");
			 return ;
			}
		System.out.println(b.getClass().getSimpleName()+"rate of Int is : "+b.rateOfInt());
		b.CreditCard();
		if(b instanceof SBI) {
			((SBI) b).yono();
			Bank.IFSC(b);
		}
		else if(b instanceof ICICI) {
			((ICICI) b).Imobile();
			Bank.IFSC(b);
		}
		else if(b instanceof Axis) {
			((Axis)b).MyAxis();
			Bank.IFSC(b);
		}
	}

	public static void main(String[] args) {
		User(CreateBank());

	}

}
