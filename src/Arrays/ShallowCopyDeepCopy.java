package Arrays;

import java.util.Arrays;

public class ShallowCopyDeepCopy {
    public static void main(String[] args) {

        int[] arr = {10,20,30,40,50};
        // ShallowCopy
//        int[] x = arr;
//        x[2] =15;
//        System.out.println(arr[2]);

        // Deep Copy
        int[] y = Arrays.copyOf(arr , arr.length);
        y[0] =100;
        System.out.println(y[0]);
        System.out.println(arr[2]);
        System.out.println(y[2]);
    }
}
