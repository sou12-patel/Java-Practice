package com.comparatorProject;

import java.util.Arrays;
import java.util.Scanner;

public class UserProgram {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		Mobile m1 = new Mobile("samsung", 6, 128, "black", 20000);
		Mobile m2 = new Mobile("OnePlus", 8, 256, "white", 28000);
		Mobile m3 = new Mobile("vivo", 4, 64, "blue", 10000);
		Mobile m4 = new Mobile("oppo", 3, 32, "red", 15000);
		Mobile[] m = { m1, m2, m3, m4 };

		System.out.println("Sort by");
		System.out.println("1.sort by name");
		System.out.println("2.sort by ram low to high");
		System.out.println("3.sort by ram high to low");
		System.out.println("4.sort by rom low to high");
		System.out.println("5.sort by rom high to low");
		System.out.println("6.sort by price low to high");
		System.out.println("7.sort by price hight to low");
		System.out.println("8. sort by price color ");

		int sortBy = sc.nextInt();

		switch (sortBy) {
		case 1:
			Arrays.sort(m, new SortByName());
			for (Mobile s : m) {
				System.out.println(s);
			}
			break;
		case 2:
			Arrays.sort(m, new SortByRamL());
			for (Mobile s : m) {
				System.out.println(s);
			}
			break;
		case 3:
			Arrays.sort(m, new SortByRamH());
			for (Mobile s : m) {
				System.out.println(s);
			}
			break;
		case 4:
			Arrays.sort(m, new SortByRomL());
			for (Mobile s : m) {
				System.out.println(s);
			}
			break;
		case 5:
			Arrays.sort(m, new SortByRomH());
			for (Mobile s : m) {
				System.out.println(s);
			}
			break;
		case 6:
			Arrays.sort(m, new SortByPriceL());
			for (Mobile s : m) {
				System.out.println(s);
			}
			break;
		case 7:
			Arrays.sort(m, new SortByPriceH());
			for (Mobile s : m) {
				System.out.println(s);
			}
			break;
		case 8:
			Arrays.sort(m, new SortByColor());
			for (Mobile s : m) {
				System.out.println(s);
			}
			break;
		default:
			System.out.println("Invalid type");
		}

	}

}
