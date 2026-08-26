package if_else;

import java.util.Scanner;
public class DivisibleBy_5or3 {
    public static void main(String[] args) {

        Scanner sc =  new Scanner(System.in);

        int n = sc.nextInt();
        if(n%5==0 || n%3==0){
            System.out.println("Divisible");
        }
        else
            System.out.println("Not Divisible");
    }
}
