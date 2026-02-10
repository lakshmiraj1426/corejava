package corejavaprograms;

import java.lang.*;
import java.io.*;
public class Test46 {
	public static void main(String[] args) {
		try {
			FileOutputStream fout=new FileOutputStream("abc.txt");
			String s="sachin tendulkar is my favourite player";
			byte b[]=s.getBytes();
			fout.write(b);
			fout.close();
			System.out.println("Success");
		}catch(Exception e) {
			System.out.println(e);
		}
	}

}
