package corejavaprograms;

public class Test15 {
    public static void main(String[] args) {
        int i = 1;
        while (i <= 15) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.print("fizzbuzz ");
            } else if (i % 3 == 0) {
                System.out.print("fizz ");
            } else if (i % 5 == 0) {
                System.out.print("buzz ");
            } else {
                System.out.print(i + " ");
            }
            i++;
        }
    }
}
