package corejavaprograms;

import java.lang.*;
public class Test37 {
	int a;
	int b;
	Test37(){
		a=5;
		b=3;
	}
	void dispVals() {
		System.out.println("a="+a+"\t"+"b="+b);
	}
	int mySum() {
		return a+b;
	}
	public static void main(String[] args) {
		Test37 t=new Test37();
		t.dispVals();
		System.out.println("Sum="+t.mySum());
	}

}
