package com.basicOpps.com.Constructor;

public class Car {
	String color;
	static int num =1000;
	int regdnum;
	Car(String c){
		color = c;
		regdnum = num++;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Car c1 = new Car("white");
		Car c2 = new Car("Black");
		c1.regdnum = 1111;
		System.out.println(c1.color+"\t"+c1.regdnum);
		System.out.println(c2.color+"\t"+c2.regdnum);

	}

}
