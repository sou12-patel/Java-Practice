package com.basicOpps.com.Constructor;

public class S {
	  int i;
	  int j ;
	  static int  s;
	  S(int a,int b,int c){
		  i = a;
		  j = b;
		  s = c;
	  }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(s);
		S s1 = new S(10,20,30);
		System.out.println(s1.i+" "+s1.j+" "+s);

	}

}
