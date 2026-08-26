package Basics;
import java.util.Scanner;
public class SI {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        float p = sc.nextInt();
        float r = sc.nextInt();
        float t = sc.nextInt();

        float SI = ( p*r*t ) / 100;
        System.out.println(SI);
    }
}
