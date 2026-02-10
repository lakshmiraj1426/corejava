package corejavaprograms;

import java.util.Scanner;
public class Test04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Principal Amount = ");
        double p = sc.nextDouble();
        System.out.print("Enter Rate of Interest = ");
        double r = sc.nextDouble();
        System.out.print("Enter Time (in years) = ");
        double t = sc.nextDouble();
        double simpleInterest = (p * r * t) / 100;
        double compoundInterest = p * Math.pow((1 + r / 100), t) - p;
        System.out.println("%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%");
        System.out.println("\t Interest Details");
        System.out.println("%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%");
        System.out.println("Simple Interest = " + simpleInterest);
        System.out.println("Compound Interest = " + compoundInterest);
        sc.close();
    }
}
