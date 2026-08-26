package Arrays;

public class Product {
    public static void main(String[] args) {

        int [] arr= {15,-7};
        int prod= 1;

        for (int i=0;i<arr.length;i++){
            prod *= arr[i];
        }
        System.out.println(prod);
    }
}
