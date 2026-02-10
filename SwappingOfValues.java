package corejavaprograms;
import java.lang.*;
public class SwappingOfValues {
	public static void main(String[] args) {
		int a=5,b=3,c;
		System.out.println("Swapping values Using temperary variable");
		System.out.println("----------------------------------------");
		System.out.println("Values before Swapping a="+a+"\t"+"b="+b);
		c=a;
		a=b;
		b=c;
		System.out.println("Values after Swapping a="+a+"\t"+"b="+b);
		System.out.println("----------------------------------------");
		System.out.println("");
		int aa=5,bb=3;
		System.out.println("Swapping values Using  Arithematic Operations");
		System.out.println("---------------------------------------------");
		System.out.println("Values before Swapping aa="+aa+"\t"+"bb="+bb);
		aa=aa+bb;
		bb=aa-bb;
		aa=aa-bb;
		System.out.println("Values after Swapping aa="+aa+"\t"+"b="+bb);
		System.out.println("");
		int aaa=5,bbb=3;
		System.out.println("Values before Swapping aaa="+aaa+"\t"+"bbb="+bbb);
		aaa=aaa*bbb;
		bbb=aaa/bbb;
		aaa=aaa/bbb;
		System.out.println("Values after Swapping aaa="+aaa+"\t"+"bbb="+bbb);
		System.out.println("----------------------------------------");
		System.out.println("");
		int a1=5,b1=3;
		System.out.println("Swapping values Using  XOR Operations");
		System.out.println("----------------------------------------");
		System.out.println("Values before Swapping a1="+a1+"\t"+"b1="+b1);
		a1=a1^b1;
		b1=a1^b1;
		a1=a1^b1;
		System.out.println("Values after Swapping a1="+a1+"\t"+"b1="+b1);
		System.out.println("----------------------------------------");
		System.out.println("");
		int a2=5,b2=3;
		System.out.println("Swapping values Using  New method");
		System.out.println("----------------------------------------");
		System.out.println("Values before Swapping a2="+a2+"\t"+"b2="+b2);
		b2=(a2+b2)-(a2=b2);
		System.out.println("Values after Swapping a2="+a2+"\t"+"b2="+b2);
	}

}
