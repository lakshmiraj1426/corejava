package corejavaprograms;

import java.lang.*;
public class Test20 {
	public static void main(String[] args) {
		int n=151,i=1,L=0,F=0;
		L=n%10;
		while(i<=n) {
			F=n%10;
			n=n/10;
		}
		if(L==F) {
			System.out.println("Cyclo number");
		}
		else {
			System.out.println("NOT a Cyclo number");
		}
	}
}
