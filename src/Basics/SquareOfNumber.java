package Basics;

import java.util.Scanner;
public class SquareOfNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a value :");
        int x= sc.nextInt();

        System.out.println("Square of number is :");
        System.out.println(x * x );
    }
}
