package corejavaprograms;

import java.lang.*;
public class Test44 {
	public static void main(String[] args) {
		int a=100,b=0,c;
		try {
			System.out.println("Begin");
			System.out.println("Ready to Dodivision");
			c=a/b;
			System.out.print("Result="+c);
			System.out.print("Division completed");
			System.out.print("Success");
		}catch(Exception e) {
			System.out.println(e);
			System.out.println(e.getMessage());
			System.out.println(e.toString());
		}
	}

}
