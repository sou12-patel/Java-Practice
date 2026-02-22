package com.basicOpps.com.Constructor;

// Copy Constructor

public class A1 {
	 int i;
	 int j;
	 A1(){}
	 public A1(int i,int j) {
		 this.i = i;
		 this.j = j;
	 }
	 A1(A1 a){
		 this.i = a.i;
		 this.j = a.j;
	 }
	 public void display() {
		 System.out.println(i+" "+j);
	 }

	public static void main(String[] args) {
		A1 a = new A1();
		A1 a1 = new A1(10,20);
		A1 a2 = new A1(a);
		A1 a3 = new A1(a1);
		A1 a4 = a1;
		//a4.i = 100;

		a1.display();
		a2.display();
		a3.display();
		//System.out.println(a1.i+"\t"+a1.j);
		//System.out.println(a2.i+"\t"+a2.j);
		//System.out.println(a3.i+"\t"+a3.j);
		//System.out.println(a4.i+"\t"+a4.j);

	}

}
