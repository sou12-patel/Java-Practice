package com.basicOpps.com.Constructor;

public class B1 {
	B1(){
		this(10);
		System.out.println("B1() Const");
	}
	B1(int i){
		this(20,30);
		System.out.println("B1(int i) Const : "+i);
	}
	B1(int i,int j){
		System.out.println("B1(int i,int j) Const : "+i+"\t"+j);
	}

	public static void main(String[] args) {
		new B1();

	}

}
