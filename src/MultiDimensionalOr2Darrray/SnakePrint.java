package MultiDimensionalOr2Darrray;

public class SnakePrint {
    public static void main(String[] args) {

        int[][] arr = {{2, 4, 5}, {5, 3, 3}, {3, 9, 8}};
        for (int i = 0; i < arr.length; i++) {
            if (i % 2 == 0) {
                for (int j = 0; j < arr[0].length; j++) {
                    System.out.print(arr[i][j] + " ");
                }
            }
            else {
                for(int j= arr.length-1; j>=0;j--){
                    System.out.print(arr[i][j] + " ");
                }
            }
            System.out.println();
        }
    }
}