package Pattern_printing;

import java.util.Scanner;

public class StarTriangleFlipped {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i=1;i<=n; i++){
            for (int j=1; j<=n+1-i; j++){  // j move from 1 to (j<=n+1-i).
                System.out.print("*"+ " ");
            }
            System.out.println();
        }
    }
}
