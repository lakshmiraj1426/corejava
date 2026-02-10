package corejavaprograms;

import java.lang.*;
public class Test36 {
	int age;
	int wings;
	double wt;
	String colour;
	void fly() {
		System.out.println("They fly to fulfill natural activities.");
	}
	void buildnest() {
		System.out.print("They build nest to live.");
	}
	public static void main(String[] args) {
		Test36 parrot=new Test36();
		parrot.age=5;
		parrot.wings=2;
		parrot.wt=5.3;
		parrot.colour="Green";
		System.out.println("Age of parrot="+parrot.age);
		System.out.println("Wings of parrot="+parrot.wings);
		System.out.println("Weigth of parrot="+parrot.wt);
		System.out.println("Colour of parrot="+parrot.colour);
		parrot.fly();
		parrot.buildnest();
	}

}
