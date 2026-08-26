package Arrays2;
public class TwoSum {

    //    public static boolean Twosum(int arr[],int target) {
//        for (int i = 0; i < arr.length; i++) {
//            for (int j = i + 1; j < arr.length; j++) {
//                if (arr[i] + arr[j] == target)
//                    return true;
//            }
//        }
//        return false;
//    }
    public static void main(String[] args) {

        int arr[] = {1, 4, 6, 5, -3};
        int target = -2;
//                boolean result = Twosum(arr,target);
//                System.out.println(result);
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] + arr[j] == target) {
                    System.out.print("Index is :" + i + "," + j);
                }

            }
        }
    }
}

        // For Index print