package Arrays;

public class MultiplyOddby2AndAddevenby10 {
//    public static void printarr(int arr[]){
//        for (int i=0;i<arr.length;i+=2){
//            arr[i]+=10;
//        }
//        for(int i=1;i<arr.length;i+=2){
//            arr[i]*=2;
//        }
//
//    }
//    public static void print(int arr[]){
//        for(int i=0;i<arr.length;i++){
//            System.out.print(arr[i]+" ");
//        }
//    }
//    public static void addAndMultipArr(int arr[]){
//        for(int i=0;i<arr.length;i++){
//            if(i % 2==0){
//                arr[i]+=10;
//            }else{
//                arr[i]*=2;
//            }
//        }
//    }
    public static void main(String[] args) {

        int[] arr = {10,20,30,40,50,60};

        for (int i=0;i<arr.length;i++){
            if (i%2==0){
                arr[i]+=10;
                    System.out.print(arr[i]+ " ");

            }
            else {
                System.out.print(arr[i]*2 + " ");
            }
        }
        System.out.println();

    }
}
