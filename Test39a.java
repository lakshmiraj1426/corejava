package corejavaprograms;

import java.lang.*;
public class Test39a {
	int l;
	int b;
	void ShwVals() {
		System.out.println("Length="+l);
		System.out.println("Breadth="+b);
	}
	int area() {
		return l*b;
	}
	public static void main(String[] args) {
		Test39a t=new Test39a();
		t.l=20;
		t.b=10;
		t.ShwVals();
		System.out.println("Area of Rectangle="+t.area());
	}

}
