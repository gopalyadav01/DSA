package Loop;

import java.util.Scanner;

public class reverse_num {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int rev=0;
        int n = sc.nextInt();
        while(n!=0){
            rev=rev*10;
            rev = n%10;
            n=n/10;
            System.out.print(rev);

        }
    }
}
