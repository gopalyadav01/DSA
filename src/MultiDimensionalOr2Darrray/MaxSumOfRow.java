package MultiDimensionalOr2Darrray;

public class MaxSumOfRow {
    public static void main(String[] args) {
        int arr[][]= {{1,3,4,5}, {4,5,3,2}, {4,9,1,9}};
        int row=-1;
        int MaxSum= Integer.MIN_VALUE;
        for(int i=0;i< arr.length;i++){
            int sum=0;
            for(int j=0; j<arr[0].length;j++){
                sum+= arr[i][j];

            }
            if(sum>MaxSum){
                MaxSum=sum;
                row=i;
            }

        }
        System.out.println(row+ " "+ MaxSum);
    }
}