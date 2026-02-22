package com.basicOpps.com.Constructor;

public class Student {
	   static int count;
	   Student(){
		   count++;
	   }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new Student();
		new Student();
		new Student();
		System.out.println(count);

	}

}
