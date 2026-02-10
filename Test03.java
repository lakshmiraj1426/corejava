package corejavaprograms;

import java.util.Scanner;
public class Test03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter The Radius = ");
        double r = sc.nextDouble();
        double pi = 3.14;
        double area = pi * r * r;
        double circumference = 2 * pi * r;
        System.out.println("%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%");
        System.out.println("\t Circle Details");
        System.out.println("%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%");
        System.out.println("Radius of Circle = " + r);
        System.out.println("Area of Circle = " + area);
        System.out.println("Circumference of Circle = " + circumference);
        sc.close();
    }
}
