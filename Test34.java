package corejavaprograms;

import java.lang.*;
import java.io.*;

public class Test34 {
    public static void main(String[] args) throws IOException {
        int a[], n, i;
        a = new int[100];

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter Size of the Array...:");
        n = Integer.parseInt(br.readLine());

        for (i = 0; i < n; i++) {
            a[i] = Integer.parseInt(br.readLine());
        }

        for (i = 0; i < n; i++) {
            System.out.print("\t" + a[i]);
        }
        System.out.println();
    }
}
