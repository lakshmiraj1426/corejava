package corejavaprograms;

public class Test12 {
    public static void main(String[] args) {
        int i = 1, c = 0, s = 0;
        while (i <= 5) {
            System.out.println("i = " + i);
            s = s + i;
            c++;
            i++;
        }
        System.out.println("Count = " + c);
        System.out.println("Sum = " + s);
        System.out.println("Average = " + ((double) s / c));
    }
}
