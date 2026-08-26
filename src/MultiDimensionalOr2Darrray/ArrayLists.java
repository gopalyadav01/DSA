package MultiDimensionalOr2Darrray;

import java.sql.Array;
import java.util.ArrayList;

public class ArrayLists {
    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<>();
        a.add(2); a.add(5); a.add(0);

        ArrayList<Integer> b = new ArrayList<>();
        b.add(4); b.add(7); b.add(6);

        ArrayList<Integer> c = new ArrayList<>();
        c.add(5); c.add(9);c.add(3);
        ArrayList<ArrayList<Integer>> arr = new ArrayList<>();
        arr.add(a); arr.add(b); arr.add(c);
        System.out.println(arr);
}
}