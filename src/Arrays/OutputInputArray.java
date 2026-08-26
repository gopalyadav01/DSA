package Arrays;

import java.util.Scanner;

public class OutputInputArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


//         int [] arr = { 5,6,7,3,-6,2,7,8,6};
//         // for print all elements
//        for (int i=0;i<=arr.length;i++){
//            System.out.print(arr[i] + " ");
//        }

        int[] arr = new int[7];

        for (int i = 0; i < 7; i++) {
            arr[i] = sc.nextInt();
        }
            for (int i = 0; i < 7; i++) {
                System.out.print(arr[i] + " ");
            }
        }
    }
