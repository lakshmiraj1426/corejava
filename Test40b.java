package corejavaprograms;

import java.lang.*;
class A2{
	void methoda() {
		System.out.println("Method of class A");
	}
}
class B2 extends A2{
	void methodb() {
		System.out.println("Method of class B");
	}
}
class C2 extends A2{
	void methodc() {
		System.out.println("Method of class C");
	}
}
class D2 extends A2{
	void methodd() {
		System.out.println("Method of class D");
	}
}
public class Test40b {
	public static void main(String[] args) {
		B2 objB2=new B2();
		objB2.methoda();
		objB2.methodb();
		
		C2 objC2=new C2();
		objC2.methoda();
		objC2.methodc();
		
		D2 objD2=new D2();
		objD2.methoda();
		objD2.methodd();
		
		
		
	}

}
