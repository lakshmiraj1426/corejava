package corejavaprograms;

import java.lang.*;
 class TestThread extends Thread{
	 public void run() {
		 try {
			 int i;
			 for(i=1;i<=10;i++) {
				 Thread.sleep(1500);
				 System.out.print(i+" ");
			 }
		 }catch(Exception e) {
			 System.out.println(e);
		 }
	 }
}
public class Test50{
	public static void main(String[] args) {
		TestThread TTO=new TestThread();
		TTO.start();
	}
}
