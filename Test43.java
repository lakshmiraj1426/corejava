package corejavaprograms;

import java.lang.*;
class Emp{
	private int eno;
	private String ename;
	private double esal;
	private char  egrade;
	public int getEno() {
		return eno;
	}
	public void setEno(int eno) {
		this.eno = eno;
	}
	public String getEname() {
		return ename;
	}
	public void setEname(String ename) {
		this.ename = ename;
	}
	public double getEsal() {
		return esal;
	}
	public void setEsal(double esal) {
		this.esal = esal;
	}
	public char getEgrade() {
		return egrade;
	}
	public void setEgrade(char egrade) {
		this.egrade = egrade;
	}	
}
public class Test43{
	public static void main(String[] args) {
		Emp E=new Emp();
		E.setEno(101);
		E.setEname("Anil");
		E.setEsal(45556.74);
		E.setEgrade('A');
		System.out.println("Eno="+E.getEno());
		System.out.println("Ename="+E.getEname());
		System.out.println("Esal="+E.getEsal());
		System.out.println("Egrade="+E.getEgrade());
		
	}
	
}
