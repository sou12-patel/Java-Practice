package Binding;

import java.util.Scanner;

class Vehicle{
	public void start() {}
	public void exlarate() {}
	public void stop() {}
}

class BMW extends Vehicle{
	@Override
	public void start() {
		System.out.println("Bmw Started");
	}
	@Override
	public void exlarate() {
		System.out.println("BMW Going");
	}
	@Override
	public void stop() {
		System.out.println("BMW Stop");
	}
}
class Audi extends Vehicle{
	@Override
	public void start() {
		System.out.println("Audi Started");
	}
	@Override
	public void exlarate() {
		System.out.println("Audi Going");
	}
	@Override
	public void stop() {
		System.out.println("Audi Stop");
	}
}
class Benz extends Vehicle{
	@Override
	public void start() {
		System.out.println("Benz Started");
	}
	@Override
	public void exlarate() {
		System.out.println("Benz Going");
	}
	@Override
	public void stop() {
		System.out.println("Benz Stop");
	}
}

public class Vehicle_Driver {
	public static void drive(Vehicle v){
		v.start();
		v.exlarate();
		v.stop();
	}
	public static Vehicle getCar() {
		Scanner s = new Scanner(System.in);
		System.out.println("1.BMW \n 2.Audi \n 3.Benz \n 4. None");
		int n = s.nextInt();
		if(n==1) return new BMW();
		else if(n==2) return new Audi();
		else if(n==3) return new Benz();
		else {
			System.out.println("Invalid input");
			return null;
		}
	}

	public static void main(String[] args) {
		drive(getCar());

	}

}
