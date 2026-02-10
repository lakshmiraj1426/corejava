package corejavaprograms;

public class Test16{
    public static void main(String[] args) {
        int i = 99;
        while (i > 0) {
            System.out.println(i + " bottles of beer on the wall, " + i + " bottles of beer.");
            System.out.println("Take one down and pass it around, " + (i - 1)
                    + " bottles of beer on the wall.\n");
            i=i-1;
        }
        System.out.println("No more bottles of beer on the wall, no more bottles of beer.");
        System.out.println("Go to the store and buy some more, 99 bottles of beer on the wall.");
    }
}
