package com.comparatorProject;

public class Mobile {
	String name;
	int ram;
	int rom;
	String color;
	int price;
	
	Mobile(String name,int ram,int rom,String color,int price){
		this.name = name;
		this.ram = ram;
		this.rom = rom;
		this.color = color;
		this.price = price;
	}
	
	@Override
	public String toString() {
		return name +" "+ram+" "+rom+" "+color+" "+price;
	}

}
