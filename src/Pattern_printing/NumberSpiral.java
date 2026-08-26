package Pattern_printing;

public class NumberSpiral {
    public static void main(String[] args) {

    hollowCylender(7 ,7);
    }
    public static void hollowCylender(int totalRows,int totalCols){
        for(int i=0;i<totalRows;i++) {
            for (int j = 0; j < totalCols; j++) {
                if (i == 0 || i == totalRows - 1 || j == 0 || j == totalCols - 1) {
                    System.out.print("1");
                } else if(i==2 || i==totalRows-2 || j==2 || j==totalCols-2){

                System.out.print(" 2 ");
            }
                System.out.println();
        }

            }
            System.out.println();

        }
    }

