package corejavaprograms;

import java.lang.*;
public class Test39b {
	static int l;
	static int b;
	static void ShwVals() {
		System.out.println("Length="+l);
		System.out.println("Breadth="+b);
	}
	static int area() {
		return l*b;
	}
	public static void main(String[] args) {
		Test39b t=new Test39b();
		Test39b.l=20;
		Test39b.b=10;
		Test39b.ShwVals();
		System.out.println("Area of Rectangle="+Test39b.area());
	}

}
