package corejavaprograms;

import java.lang.*;
public class Test18 {
	public static void main(String[] args) {
		int i=1,n=153,s=0,r;
		while(i<=n) {
			r=n%10;
			s=s+r;
			n=n/10;
		}
		System.out.println("sum="+s);
	}
}
