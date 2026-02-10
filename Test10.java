package corejavaprograms;

import java.util.Scanner;
public class Test10{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter First Number = ");
        int a = sc.nextInt();
        System.out.print("Enter Second Number = ");
        int b = sc.nextInt();
        int big = (a > b) ? a : b;
        System.out.println("Big Number = " + big);
        sc.close();
    }
}
