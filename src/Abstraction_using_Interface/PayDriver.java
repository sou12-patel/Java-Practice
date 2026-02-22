package Abstraction_using_Interface;

import java.util.Scanner;

interface Payble{
	void pay();
}
class UPI implements Payble{
	@Override
	public void pay() {
		System.out.println("Paid by using UPI");
	}
}
class CreditCard implements Payble{
	@Override
	public void pay() {
		System.out.println("Paid by using CreditCard");
	}
}
class NetBank implements Payble{
	@Override
	public void pay() {
		System.out.println("Paid by using NetBanking");
	}
}

public class PayDriver {
	public static Payble get() {
		Scanner s = new Scanner(System.in);
		System.out.println("1.UPI \n 2.CreditCard \n 3.NetBank \n 4.None");
		int n = s.nextInt();
		if(n==1) return new UPI();
		else if(n==2) return new CreditCard();
		else if(n==3) return new NetBank();
		else {
			System.out.println("Invalid Input");
			return null;
		}
		
	}
	public static void sent(Payble p) {
		if(p==null) {
			System.out.println("Please select right option ");
		}
		else
	         p.pay();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
          sent(get());
	}

}
