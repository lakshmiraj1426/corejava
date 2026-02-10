package corejavaprograms;

import java.lang.*;
 class TThree extends Thread {
	public void run() {
		System.out.println("Thread is running"+Thread.currentThread());
	}
}
 public class Test49{
	public static void main(String[] args) {
		TThree t1=new TThree();
		TThree t2=new TThree();
		t1.start();
		t2.start();
	}
}
