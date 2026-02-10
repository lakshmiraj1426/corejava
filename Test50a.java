package corejavaprograms;

import java.lang.*;
class TestThreadOne implements Runnable {
	public void run() {
		try {
			for(int i=1;i<=10;i++) {
				Thread.sleep(1500);
				System.out.print(i+" ");
			}
		}catch(Exception e) {
			System.out.println(e);
		}
	}
}
public class Test50a{
	public static void main(String[] args) {
		TestThreadOne TTOO=new TestThreadOne();
		Thread t=new Thread(TTOO);
		t.start();
	}
}