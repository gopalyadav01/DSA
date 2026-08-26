package if_else;

import java.util.Scanner;
public class Absolut_Value {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        if(n>=0){

            System.out.println(n);
        }
        else
            System.out.println(-n);
    }
}
