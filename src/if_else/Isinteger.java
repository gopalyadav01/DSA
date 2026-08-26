package if_else;
import java.util.Scanner;
public class Isinteger {
    public static void main(String[] args){

        Scanner sc =  new Scanner(System.in);

        double n = sc.nextDouble();
        int a = (int)n;
        if(n-a==0){
            System.out.println("It is a Integer Value");
        }
        else
            System.out.println("It is not a Integer Value");
    }
}
