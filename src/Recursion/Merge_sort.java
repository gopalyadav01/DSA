package Recursion;

public class Merge_sort {
    public static void main(String[] args) {
        int [] arr = {2,5,4,3,6,7,1,8};
        mergeSort(arr);
        for (int ele : arr) System.out.print(ele+ " ");
    }

    private static void mergeSort(int[] arr) {
        int n = arr.length;
        if(n==1) return;
         // step 1 , create 2 new array
        int [] a = new int[n/2];
        int [] b = new int[n-n/2];
        // step 2 , copy paste array into a and b
        int idx = 0;
        for (int i=0;i<a.length;i++)
            a[i]= arr[idx++];
        for (int i=0;i<b.length;i++)
            b[i]= arr[idx++];
        // Magic
        mergeSort(a);
        mergeSort(b);
        // merge a and b into arr
        merge(a,b,arr);
    }

    private static void merge(int[] a, int[] b, int[] c) {
        int i =0 , j = 0, k = 0 ;
        while (i<a.length && j< b.length) {
            if (a[i] <= b[j]) {
                c[k] = a[i];
                i++;
                k++;
            } else {
                c[k] = b[j];
                k++;
                j++;
            }
        }
            while (i<a.length){
                c[k++] = a[i++];
            }
            while (j<b.length){
                c[k++] = b[j++];
            }

        }
    }