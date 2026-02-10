package corejavaprograms;

import java.util.Scanner;
public class Test11{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("===== Fruit Menu =====");
        System.out.println("1. Apple");
        System.out.println("2. Mango");
        System.out.println("3. Orange");
        System.out.print("Enter your choice: ");
        int i= sc.nextInt();
        if (i == 1) {
            System.out.println("if-else: Apple selected");
        } else if (i == 2) {
            System.out.println("if-else: Mango selected");
        } else if (i== 3) {
            System.out.println("if-else: Orange selected");
        } else {
            System.out.println("if-else: Invalid choice");
        }
        switch (i) {
            case 1:
                System.out.println("switch: Apple selected");
                break;
            case 2:
                System.out.println("switch: Mango selected");
                break;
            case 3:
                System.out.println("switch: Orange selected");
                break;
            default:
                System.out.println("switch: Invalid choice");
        }
        sc.close();
    }
}
