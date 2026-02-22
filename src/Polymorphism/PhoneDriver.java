package Polymorphism;

import java.util.Scanner;

interface Sim{
	void connect();
}
class JIO implements Sim{
	@Override
	public void connect() {
		System.out.println("Call connected by JIO........");
		}
}
class Airtel implements Sim{
	@Override
	public void connect() {
		System.out.println("Call connected by Airtel......");
	}
}
class VI implements Sim{
	@Override
	public void connect() {
		System.out.println("Call connected by VI......");
	}
}

class Phone{
	Sim s;
	public Phone(Sim s) {
		this.s = s;
	}
	public void call() {
		if(s==null) {
			System.out.println("You cannot connect to sim....");
			return ;
		}
		s.connect();
	}
	
}
public class PhoneDriver {
	public static Sim get() {
		Scanner s = new Scanner(System.in);
		System.out.println("1.JIO \n 2.Airtel \n 3.VI \n 4. None");
		int n = s.nextInt();
		if(n==1) return new JIO();
		else if(n==2) return new Airtel();
		else if(n==3) return new VI();
		else {
			System.out.println("Invalid Sim");
			return null;
		}
	}

	public static void main(String[] args) {
		Phone p = new Phone(get());
		p.call();

	}

}
