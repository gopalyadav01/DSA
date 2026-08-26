package Arrays;

public class SearcyInArray {
    public static void main(String[] args) {
        int[] arr = {2,4,-5,6,9,7};
        int target= 6;
        search(arr,target);
    }
    public static void search(int arr[],int target){
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]==target){
                System.out.println("Element Found");
                return;
            }
        }
        System.out.println("Not Found");
    }
}
