package com.comparatorProject;

import java.util.Comparator;

public class SortByName implements Comparator {

	@Override
	public int compare(Object o1, Object o2) {
		Mobile m1 = (Mobile) o1;
		Mobile m2 = (Mobile) o2;

		return m1.name.compareTo(m2.name);
	}
}

//  --> sort by ram low to high 
class SortByRamL implements Comparator {
	@Override
	public int compare(Object o1, Object o2) {
		Mobile m1 = (Mobile) o1;
		Mobile m2 = (Mobile) o2;

		return m1.ram - m2.ram;
	}
}

//-->  sort by  ram high to low
class SortByRamH implements Comparator {
	@Override
	public int compare(Object o1, Object o2) {
		Mobile m1 = (Mobile) o1;
		Mobile m2 = (Mobile) o2;

		return m2.ram - m1.ram;
	}
}

//--> sort by rom low  to high
class SortByRomL implements Comparator {
	@Override
	public int compare(Object o1, Object o2) {
		Mobile m1 = (Mobile) o1;
		Mobile m2 = (Mobile) o2;

		return m1.rom - m2.rom;
	}
}

//--->sort by rom high to low 
class SortByRomH implements Comparator {
	@Override
	public int compare(Object o1, Object o2) {
		Mobile m1 = (Mobile) o1;
		Mobile m2 = (Mobile) o2;

		return m2.rom - m1.rom;
	}
}

//---> sort by price low to high

class SortByPriceL implements Comparator {

	@Override
	public int compare(Object o1, Object o2) {
		Mobile m1 = (Mobile) o1;
		Mobile m2 = (Mobile) o2;
		return m1.price - m2.price;
	}

}

//--> sort by price High to low 

class SortByPriceH implements Comparator{

	@Override
	public int compare(Object o1, Object o2) {
		Mobile m1 = (Mobile) o1;
		Mobile m2 = (Mobile) o2;
		return m2.price-m1.price;
	}
}
	
 class SortByColor implements Comparator{

	@Override
	public int compare(Object o1, Object o2) {
		Mobile m1 = (Mobile) o1;
		Mobile m2 = (Mobile) o2;
		return m1.color.compareTo(m2.color);
	}
	 

	
}