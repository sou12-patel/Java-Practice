package Downcasting;

import java.util.Scanner;

class Vehicle {
	public void start() {
		System.out.println("Vehicle Start");
		}
	public void accelarate() {
		System.out.println("Vehicle going......");
	}
	public void stop() {
		System.out.println("Vehicle Stop");
	}
}
class BMW extends Vehicle{
	@Override
	public void start() {
		System.out.println("BMW Start");
		}
	@Override
	public void accelarate() {
		System.out.println("BMW going......");
	}
	@Override
	public void stop() {
		System.out.println("BMW Stop");
	}
	public void Autopilate() {
		System.out.println("BMW Autopilate");
	}
}
class Benz extends Vehicle{
	@Override
	public void start() {
		System.out.println("Benz Start");
		}
	@Override
	public void accelarate() {
		System.out.println("Benz going......");
	}
	@Override
	public void stop() {
		System.out.println("Benz Stop");
	}
	public void gps() {
		System.out.println("Benz gps");
	}
	
}
class Audi extends Vehicle{
	@Override
	public void start() {
		System.out.println("Audi Start");
		}
	@Override
	public void accelarate() {
		System.out.println("Audi going......");
	}
	@Override
	public void stop() {
		System.out.println("Audi Stop");
	}
	public void abs() {
		System.out.println("Audi abs");
	}
}

public class VehicleDriver {
	public static Vehicle getCar() {
		System.out.println("1. BMW \n 2. Benz \n 3. Audi \n 4. None");
		Scanner s = new Scanner(System.in);
		int n = s.nextInt();
		if(n==1) return new BMW();
		else if(n==2) return new Benz();
		else if(n==3) return new Audi();
		else {
			System.out.println("Invalid Input");
			return null;
		}
	}
		public static void Drive(Vehicle v) {
			v.start();
			v.accelarate();
			if(v instanceof BMW) ((BMW)v).Autopilate();
			else if(v instanceof Benz) ((Benz)v).gps();
			else if(v instanceof Audi) ((Audi) v).abs();
			v.stop();
		
		
	}

	public static void main(String[] args) {
		Drive(getCar());

	}

}
