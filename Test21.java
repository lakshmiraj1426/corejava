package corejavaprograms;

import java.lang.*;
import java.util.*;
public class Test21 {
	public static void main(String[] args) {
		int num,i=2;
		boolean flag=false;
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a number...:");
		num=sc.nextInt();
		while(i<=num/2) {
			if(num%i==0) {
				flag=true;
				break;
			}
			++i;
		}
		if(!flag) {
			System.out.println(num+" "+"is a prime number.");
		}else {
			System.out.println(num+" "+"is not a prime number.");
		}
	}

}
