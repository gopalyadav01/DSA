package MultiDimensionalOr2Darrray;

public class Transpose {
    public static void main(String[] args) {

        int arr[][] = {{2, 4, 1, 6}, {4, 6, 5, 7}, {8, 9, 7, 4}, {6, 0, 8, 7}};
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr[0].length; j++) {
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j =0; j < arr[0].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}