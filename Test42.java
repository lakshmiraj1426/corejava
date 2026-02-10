package corejavaprograms;

import java.lang.*;
class person{
	void walk() {
		System.out.println("person walks slowly");
	}
}
class Employee extends person{
	void walk() {
		System.out.println("Employee walks speedly");
	}
}
public class Test42 {
	public static void main(String[] args) {
		Employee E=new Employee();
		E.walk();
	}

}
