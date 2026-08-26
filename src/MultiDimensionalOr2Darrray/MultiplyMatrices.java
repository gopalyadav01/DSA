package MultiDimensionalOr2Darrray;

import java.util.ArrayList;

public class MultiplyMatrices {
    public static void main(String[] args) {}

    public ArrayList<ArrayList<Integer>> multiply(int[][] a, int[][] b) {
        int n = a.length;
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        for(int i=0;i<n;i++){
            ans.add(new ArrayList<>());
            for (int j=0;j<n;j++){
                int sum=0;
                for (int k=0;k<n;k++){
                    sum += (a[i][k] * b[k][j]);
                }
                ans.get(i).add(sum);
            }
        }
        return ans;
    }
}
