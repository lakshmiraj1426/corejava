package corejavaprograms;

import java.util.Scanner;
public class Test09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Number = ");
        int x = sc.nextInt();
        if (x >= 0) {
            if (x == 0) {
                System.out.println("Number is Zero");
            } else {
                System.out.println("Number is Positive");
            }
        } else {
            System.out.println("Number is Negative");
        }
        sc.close();
    }
}
