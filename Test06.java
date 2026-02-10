package corejavaprograms;

import java.util.Scanner;
public class Test06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Temperature in Celsius = ");
        double celsius = sc.nextDouble();
        double fahrenheit = (celsius * 9 / 5) + 32;
        System.out.print("Enter Temperature in Fahrenheit = ");
        double f = sc.nextDouble();
        double c = (f - 32) * 5 / 9;
        System.out.println("%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%");
        System.out.println("\t Temperature Conversion");
        System.out.println("%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%");
        System.out.println("Celsius to Fahrenheit = " + fahrenheit);
        System.out.println("Fahrenheit to Celsius = " + c);
        sc.close();
    }
}
