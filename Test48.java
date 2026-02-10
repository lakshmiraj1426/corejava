package corejavaprograms;

import java.lang.*;
import java.io.*;
public class Test48  extends Thread{
	public void run() {
		System.out.print("Thread is running");
	}
	public static void main(String[] args) {
		Test48 t =new Test48();
		t.start();
	}

}
