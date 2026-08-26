package if_else;

import java.util.Scanner;

public class ternary_operator {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);

        System.out.println("Enter 1st Number");
        int a = sc.nextInt();

//        if(a%2==0) System.out.println("even");
//        else System.out.println("odd");

        // using ternary- Condition ? Sach : Jhooth

        System.out.println((a%2==0) ? "Even" : "Odd");
    }
}
