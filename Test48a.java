package corejavaprograms;

import java.lang.*;
public class Test48a implements Runnable {
	public void run() {
		System.out.println("Thread is running");
	}
	public static void main(String[] args) {
		Test48a t=new Test48a();
		Thread T=new Thread(t);
		T.start();
	}

}
