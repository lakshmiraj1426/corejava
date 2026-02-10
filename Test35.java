package corejavaprograms;

import java.lang.*;
import java.io.*;

public class Test35 {
    public static void main(String[] args) throws IOException {
        int a[], n, i,c=0,s=0,max,min;
        a = new int[100];
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Enter Size of the Array...:");
        n = Integer.parseInt(br.readLine());
        for (i = 0; i < n; i++) {
            a[i] = Integer.parseInt(br.readLine());
        }
        max=a[0];
        min=a[0];
        for (i = 0; i < n; i++) {
            System.out.print("\t" + a[i]);
        if(a[i]>max) {
        	max=a[i];
        }else if(a[i]<min) {
        	min=a[i];
        }
        c=c+1;
        s=s+a[i];
        }
        System.out.println();
        System.out.println("Count="+c);
        System.out.println("Sum="+s);
        System.out.println("Average="+(s/c));
        System.out.println("Max="+max);
        System.out.println("Min="+min);
    }
}
