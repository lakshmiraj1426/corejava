package corejavaprograms;

import java.lang.*;
public class Test32 {
	public static void main(String[] args) {
		int a[],c=0,s=0,i;
		a=new int[5];
		a[0]=10;
		a[1]=20;
		a[2]=30;
		a[3]=40;
		a[4]=50;
		for(i=0;i<a.length;i++) {
			System.out.print("\t"+a[i]);
			c=c+1;
			s=s+a[i];
		}
		System.out.println();
		System.out.println("count="+c);
		System.out.println();
		System.out.println("Average="+(s/c));
		System.out.println();
		System.out.print("sum="+s);
	}

}
