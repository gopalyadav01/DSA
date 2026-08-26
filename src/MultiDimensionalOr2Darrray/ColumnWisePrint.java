package MultiDimensionalOr2Darrray;

public class ColumnWisePrint {
    public static void main(String[] args) {

        int [][] arr = { {2,4,5}, {5,3,3}, { 3,9,8}};
        for(int i=0; i<arr[0].length;i++){
            for (int j=0;j< arr.length;j++){
                System.out.print(arr[j][i] + " ");
            }
            System.out.println();
        }
    }
}
