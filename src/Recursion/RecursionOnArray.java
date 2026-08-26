package Recursion;

public class RecursionOnArray {
    public static void main(String[] args) {

        int [] arr = { 3,5,1,4,6,7,3,9};
        recPrint(arr,0);
    }
    public static void recPrint(int [] arr, int idx){
        int n = arr.length;
        if (idx == n) return;
        System.out.print(arr[idx] + " ");
        recPrint(arr,idx+1);
    }
}
