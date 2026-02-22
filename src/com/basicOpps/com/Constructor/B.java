package com.basicOpps.com.Constructor;

public class B {
	B(int i){
		System.out.println("B(int i) is exeuted :"+i);
	}

	public static void main(String[] args) {
		//new  B(); CTE
		new B(10);
		new B(30);

	}

}
