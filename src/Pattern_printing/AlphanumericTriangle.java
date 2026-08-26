package Pattern_printing;

import java.util.Scanner;

public class AlphanumericTriangle {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            if (i % 2 != 0) {

                for (int j = 1; j <= i; j++) {
                    System.out.print(j + " ");
                }
            }
            else {
                char ch= 'A';
                for (int j=1; j<=i; j++){
                    System.out.print(ch +" ");
                    ch++;
                }
            }
            System.out.println();
        }
    }
}

