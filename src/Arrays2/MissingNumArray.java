package Arrays2;

public class MissingNumArray {
    public static void main(String[] args) {
        int[] arr = {2, 4, 5, 1};
        int n = arr.length +1 ;
        int sum = n * (n + 1) / 2;
        int arrSum = 0;
        for (int i = 0; i < arr.length; i++) {
            arrSum += arr[i];
        }
            int missing = sum - arrSum;
            System.out.print(missing + " ");
        }
    }