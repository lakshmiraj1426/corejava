package corejavaprograms;

import java.lang.*;
public class Test41 {
	int a;
	int b;
	int c;
	int mySum() {
		return a+b+c;
	}
	int mySum(int x,int y){
		a=x;
		b=y;
		return x+y;
	}
	int mySum(int x,int y ,int z) {
		a=x;
		b=y;
		return x+y+z;
	}
	public static void main(String[] args) {
		Test41 t=new Test41();
		t.a=1;
		t.b=2;
		t.c=3;
		System.out.println("Sum="+t.mySum());
		System.out.println("Sum="+t.mySum(10,20));
		System.out.println("Sum="+t.mySum(7,9,11));
	}
	

}
