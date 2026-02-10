package corejavaprograms;

import java.lang.*;
import java.util.*;
public class Test02 {
	public static void main(String[] args) {
		Scanner Sc=new Scanner(System.in);
		double base;
		System.out.print("Enter the Base=");
		base=Sc.nextDouble();
		double heigth;
		System.out.print("Enter the Heigth=");
		heigth=Sc.nextDouble();
		Double Area = base*heigth/2;
		System.out.println("************************************");
		System.out.print("\t Area of Triangle ");
		System.out.println("************************************");
		System.out.println("The base of triangle="+base);
		System.out.println("The heigth of Triangle="+heigth);
		System.out.println("Area of Triangle="+Area);
		Sc.close();
	}
}
