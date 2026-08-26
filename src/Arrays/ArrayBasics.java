package Arrays;

import java.util.Scanner;

public class ArrayBasics {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] x = {6,19,7,69,9,171,5 };
    // indexing
        System.out.println(x[4]);

        // update elements

        x[3]= 89;
        System.out.println(x[3]);

        // Another Methods.......................................................................................

        int[] arr = new int[4];
        arr[0] = 50;
        arr[1] = 35;
        arr[2] = 25;
        arr[3] = - 15;

    }
}
