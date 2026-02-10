package corejavaprograms;

import java.lang.*;
import java.io.*;
public class Test47 {
	public static void main(String[] args) {
		try {
			FileWriter fw=new FileWriter("Raj.txt");
			fw.write("My Name is Sachin");
			fw.close();
			System.out.println("Success");
			FileReader fr=new FileReader("Raj.txt");
			int i=0;
			while((i=fr.read())!=-1) {
				System.out.print((char)i);
			}
			fr.close();
		}catch(Exception e) {
			System.out.println(e);
		}
	}

}
