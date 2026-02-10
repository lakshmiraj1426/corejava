package corejavaprograms;

import java.lang.*;
import java.io.*;
public class Test46b {
	public static void main(String[] args) throws Exception {
		FileInputStream fin=new FileInputStream("abc.txt");
		FileOutputStream fout=new FileOutputStream("xyz.txt");
		int i=0;
		while((i=fin.read())!=-1) {
			fout.write((byte)i);
		}
		fin.close();
		System.out.println("Success");
		FileInputStream Xin=new FileInputStream("xyz.txt");
		int j=0;
		while((j=Xin.read())!=-1) {
			System.out.print((char)j);
		}
		Xin.close();
	}

}
