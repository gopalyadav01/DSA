package Sorting;

public class BubbleSort {
    public static void print(int[] arr) {
        for (int ele : arr) {
            System.out.print(ele + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        int[] arr = {3, -4, 5, 7, 2, 1, 0};
        int n = arr.length;
        print(arr);
//        for (int i =0; i < n; i++) {
//            for (int j = 0; j < n-1-i ; j++) {
//                if (arr[j] > arr[j + 1]) {
//                    int temp = arr[j];
//                    arr[j] = arr[j + 1];
//                    arr[j + 1] = temp;
//                }
//            }
//        }

       // Optimized Bubble sort code

            for (int i=0;i<n;i++){
                int swaps = 0;
                for (int j=0;j<n-1-i;j++)
                    if (arr[j] > arr[j + 1]) {
                        int temp = arr[j];
                        arr[j] = arr[j + 1];
                        arr[j + 1] = temp ;
                        swaps++;
                    }
                if (swaps==0)break;
            }
        print(arr);
    }
}