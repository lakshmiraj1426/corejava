package corejavaprograms;

import java.lang.*;
public class Test25 {
	public static void main(String[] args) {
		int i=1;
		do {
			int j=1;
			do {
				System.out.print("*");
				j=j+1;
			}while(j<=5);
			i=i+1;
			System.out.println();
		}while(i<=5);
	}

}
