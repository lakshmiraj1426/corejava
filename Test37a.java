package corejavaprograms;

import java.lang.*;
public class Test37a {
	int a;
	int b;
	Test37a(int x,int y){
		a=x;
		b=y;
	}
	void dispVals() {
		System.out.println("a="+a+"\t"+"b="+b);
	}
	int mySum() {
		return a+b;
	}
	public static void main(String[] args) {
		Test37a t=new Test37a(20,10);
		t.dispVals();
		System.out.println("Sum="+t.mySum());
	}

}
