package Method;

import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public class Builtin {
    public static void main(String[] args) {

        Scanner sc= new Scanner(System.in);

//        int a= sc.nextInt();
//        int b= sc.nextInt();
//        int c= sc.nextInt();
//        int d= sc.nextInt();
        // for max
//        System.out.println( Math.max (Math.max(Math.max(a,b),c),d) );
//        // for min
//        System.out.println( Math.min(Math.min(Math.min(a,b),c),d) );
        // power
        System.out.println(Math.pow(2.55565,3.56785));
        System.out.println(Math.pow(2,-3));
        System.out.println(Math.pow(-2,-2));
        System.out.println(Math.pow(-3.1415,-3.1415));
        System.out.println(Math.pow(2,0));
        System.out.println(Math.pow(0,0));
    }
}
