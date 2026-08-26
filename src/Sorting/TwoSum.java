package Sorting;

import java.util.Arrays;

public class TwoSum {
    public static void main(String[] args) {

        int[] arr = {1, 3, 2, 5, 8, 4, -1};
        Arrays.sort(arr);
        // After sort {-1,1,2,3,4,5,8}..
        int target = 13;
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            for (int j = n - 1; j < n; j++) {
                    if (arr[i] + arr[j] == target)
                        System.out.println("Index is :" + i + ","+ j);
            }
        }
    }
}