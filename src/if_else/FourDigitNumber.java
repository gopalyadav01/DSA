package if_else;
import java.util.Scanner;
public class FourDigitNumber {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        if(n>999 && n<10000){
            System.out.println("It is a four digit number");
        }
        else
            System.out.println("Not a four digit number");
    }
}
