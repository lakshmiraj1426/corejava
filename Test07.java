package corejavaprograms;

import java.util.Scanner;
public class Test07{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your Name..: ");
        String name = sc.nextLine();
        System.out.print("Enter your Age..: ");
        int age = sc.nextInt();
        System.out.println("%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%");
        System.out.println("\t Entered Details");
        System.out.println("%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%");
        System.out.println("Name = " + name);
        System.out.println("Age = " + age);
        sc.close();
    }
}
