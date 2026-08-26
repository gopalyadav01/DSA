package Recursion;

import java.util.Scanner;

public class Increasing_Decreasing {
    static int n;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        print(n);
    }
    public static void print(int n){
        if (n==0) return;
        System.out.print(n + " ");
        print(n-1);
        if (n!=1) // if use if we didnt want duplicate 1
         System.out.print(n + " ");
    }
}
