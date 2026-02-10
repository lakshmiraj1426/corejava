package corejavaprograms;

import java.lang.*;
class A1{
	void methoda() {
		System.out.println("Method of class A");
	}
}
class B1 extends A1{
	void methodb() {
		System.out.println("Method of class B");
	}
}
class C1 extends B1{
	void methodc() {
		System.out.println("method of class C");
	}
}
public class Test40a {
	public static void main (String[] args) {
		B1 objB1=new B1();
		objB1.methoda();
		objB1.methodb();
		C1 objC1=new C1();
		objC1.methoda();
		objC1.methodb();
		objC1.methodc();
	}

}
