package corejavaprograms;

import java.lang.*;
public class Test17 {
	public static void main(String[] args){
		int i=1,n=153,c=0;
		while(i<=n) {
			n=n/10;
			c=c+1;
		}
		System.out.println("count="+c);
	}
}
