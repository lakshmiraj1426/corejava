package corejavaprograms;

import java.lang.*;
public class Test28 {
	public static void main(String[] args) {
		int i;
		for (i=1;i<=15;i++) {
			if(i%2==0) {
				continue;
			}
			System.out.print(i+" ");
		}
	}

}
