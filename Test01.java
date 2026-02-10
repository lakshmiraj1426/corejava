package corejavaprograms;

import java.lang.*;
import java.util.*;
public class Test01 {
	public static void main(String[] args) {
		Scanner Sc=new Scanner(System.in);
		double L;
		System.out.print("Enter Length of Rectangle=");
		L=Sc.nextDouble();
		double B;
		System.out.print("Enter breadth of Rectangle=");
		B=Sc.nextDouble();
		double Area=L*B;
		System.out.println("===============================");
		System.out.print("\t Area of Rectangle");
		System.out.println("===============================");
		System.out.println("The length of Rectangle="+L);
		System.out.println("The Breadth of Rectangle="+B);
		System.out.println("Area of The Rectangle="+Area);
		Sc.close();
	}
}
