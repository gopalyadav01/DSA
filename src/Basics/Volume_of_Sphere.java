package Basics;

import java.util.Scanner;
public class Volume_of_Sphere {
    public static void main(String[] args) {
                // Volume of sphere = 4/3*pi*r*r*r

            Scanner sc = new Scanner(System.in);
            int r = sc.nextInt();
            System.out.println(4.0 / 3 * 3.14 * r * r * r);
    }
}
