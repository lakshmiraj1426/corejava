package corejavaprograms;

public class Test13{
    public static void main(String[] args) {
        int i = 1, C = 0, S = 0, Ce = 0, Se = 0, Co = 0, So = 0;
        System.out.println("Numbers:");
        System.out.println("====================");
        while (i <= 10) {
            System.out.println("i = " + i);
            C = C + 1;
            S = S + i;
            if (i % 2 == 0) {
                Ce = Ce + 1;
                Se = Se + i;
            } else {
                Co = Co + 1;
                So = So + i;
            }
            i=i+1;
        }
        System.out.println("====================");
        System.out.println("RESULTS");
        System.out.println("====================");
        System.out.println("Total Count = " + C);
        System.out.println("Total Sum = " + S);
        System.out.println("Total Average = " + ((double) S / C));
        System.out.println("====================");
        System.out.println("Even Count = " + Ce);
        System.out.println("Even Sum = " + Se);
        System.out.println("Even Average = " + ((double) Se / Ce));
        System.out.println("====================");
        System.out.println("Odd Count = " + Co);
        System.out.println("Odd Sum = " + So);
        System.out.println("Odd Average = " + ((double) So / Co));
    }
}
