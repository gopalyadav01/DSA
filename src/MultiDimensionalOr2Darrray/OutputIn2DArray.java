package MultiDimensionalOr2Darrray;

import java.util.Scanner;

public class OutputIn2DArray {
    public static void main(String[] args) {

        // for given input
        //  int [][] arr = new int[3][4];
//        int [][] arr= {{3,4,5,6},{4 ,5 ,6, 2}, {1, 2,7,8 }};
//        for(int i =0; i< arr.length;i++){
//            for(int j=0; j< arr[0].length;j++){
//                System.out.print(arr[i][j] + " ");
//            }
//            System.out.println();
//        }

        // for user input

        Scanner sc = new Scanner(System.in);
        int[][] arr = new int[3][4];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                arr[i][j] = sc.nextInt();
            }
            System.out.println();
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}