package Loop;

import java.util.Scanner;

public class Display_AP {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//
//        int n = sc.nextInt();
//        for (int i=2; i<= n ;i=i+3){
//            System.out.println(i);
//        }
//

        // for terms
//        int n = sc.nextInt();
//        for(int i=3; i<=3*n-1 ; i=i+3){
//            System.out.print(i + " ");
//        }



        //99,95,91,87,83,.....

        int n = sc.nextInt();
        for (int i=99; i>0; i= i-4){
            System.out.print( i + " ");
        }
    }
}
