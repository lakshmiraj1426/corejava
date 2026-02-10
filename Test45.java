package corejavaprograms;

import java.lang.*;
class InvalidAgeException extends Exception{
	int x;
	public String toString() {
		return "you are not eligible to vote";
	}
}
class Demo{
	 void ageCheck(int age) throws InvalidAgeException{
		 if(age<18) {
			 throw new InvalidAgeException();
		 }else {
			 System.out.println("you are Eligible to vote");
		 }
	 }
}
public class Test45 {
	public static void main(String[] args) {
		Demo D=new Demo();
		try {
			D.ageCheck(20);
		}catch(InvalidAgeException e) {
			e.printStackTrace();
		}finally {
			System.out.println("Ask other to vote");
		}
	}

}
