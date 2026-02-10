package corejavaprograms;

import java.util.Scanner;

public class Test08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter First Number = ");
        int a = sc.nextInt();
        System.out.print("Enter Second Number = ");
        int b = sc.nextInt();
        if (a > b) {
            System.out.println("Big Number = " + a);
        } else if (b > a) {
            System.out.println("Big Number = " + b);
        } else {
            System.out.println("Both Numbers are Equal");
        }
        sc.close();
    }
}
