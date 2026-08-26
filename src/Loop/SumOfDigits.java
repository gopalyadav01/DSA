package Loop;

import java.util.Scanner;

public class SumOfDigits {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int rev= 0;
        int sum=0;
        while(n!=0){
            sum = sum+(n%10);
            n = n/10;
        }
        System.out.println((sum>0)? sum: -sum);


         rev = rev*10 + sum;

        System.out.println(rev);
    }

}
