package Basics;
import java.util.Scanner;
public class Taking_input_from_user {
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);

        int x = sc.nextInt();
        System.out.println(3.1415 * x * x );

        double y= sc.nextDouble();
        System.out.println(3.1415 * y * y);
    }
}
