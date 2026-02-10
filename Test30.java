package corejavaprograms;

import java.lang.*;
public class Test30 {
	public static void main(String[] args) {
		int a[];
		a=new int[5];
		a[0]=10;
		a[1]=20;
		a[2]=30;
		a[3]=40;
		a[4]=50;
		int i;
		for(i=0;i<a.length;i++) {
			System.out.print("\t"+a[i]);
		}
	}

}
