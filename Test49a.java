package corejavaprograms;

import java.lang.*;
class TFour extends Thread  {
	public void run() {
		System.out.println("Thread is running"+Thread.currentThread());
	}
}
public class Test49a{
	public static void main(String[] agrs) {
		TFour t1=new TFour();
		TFour t2=new TFour();
		t1.setPriority(Thread.MIN_PRIORITY);
		t2.setPriority(Thread.MAX_PRIORITY);
		System.out.println(t1.currentThread());
		t1.start();
		System.out.println(t2.currentThread());
		t2.start();
	}
}
