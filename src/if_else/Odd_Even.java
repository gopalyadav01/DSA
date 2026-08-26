package if_else;

import java.util.Scanner;
public class Odd_Even {
    public static void main(String[] args) {

        int n = 11;
        if(n%2==0){
            System.out.println("Even");
        }
        else
            System.out.println("Odd");

        // output from user.....

        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        if(a%2==0){
            System.out.println("Even");
        }
        else
            System.out.println("Odd");
    }
}
