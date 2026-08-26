package Arrays;

import java.util.ArrayList;

public class ArrayListAndVector {
    public static void main(String[] args) {

        ArrayList<Integer> arr = new ArrayList<>();
        // for adding element in this array list arr
        arr.add(25);
        arr.add(22);
        arr.add(20);
        // For index print
        System.out.println(arr.get(2));
        // For change the element through index
        arr.set(2,30);
        System.out.println(arr.get(2));
        // For print whole array
        System.out.println(arr);

    }
}
