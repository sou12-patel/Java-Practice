package com.basicOpps.com.Constructor;

public class Emp {
	 String name ;
	 int age;
	 int id;
	 Emp(String name,int age,int id){
		 this.name = name;
		 this.age = age;
		 this.id = id;
	 }
	 public void display() {
		 System.out.println(name+"\t"+age+"\t"+id);
	 }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Emp e = new Emp("ram",25,4);
		Emp e1 = new Emp("sahil",26,2);
		e1.display();
		e.display();
          
	}

}
