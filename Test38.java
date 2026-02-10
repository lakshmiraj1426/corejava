package corejavaprograms;

import java.lang.*;
public class Test38 {
	int a;
	int b;
	Test38(int a,int b){
		this.a=a;
		this.b=b;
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
