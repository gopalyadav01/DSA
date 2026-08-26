package Basics;
import java.util.Scanner;
public class SumOfTwo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Numbers are : ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Sum of a and b is  : ");
        System.out.println(a+b);
    }
}
