package if_else;

import java.util.Scanner;

public class Profit_Loss {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        // if - else
        /*double sp = sc.nextDouble();
        double cp = sc.nextDouble();

        if (sp > cp) {
            System.out.println("Profit");
        }  else {
            System.out.println("Loss");
        }*/

        //only if

        System.out.println("SP is :");
        double sp = sc.nextDouble();
        System.out.println("CP is :");
        double cp = sc.nextDouble();

        if(sp>cp) System.out.println("Profit is : " + (sp-cp));
        if(sp<cp) System.out.println("Loss is : "+(cp-sp));
        if(sp==cp) System.out.println("No profit No loss");

        }
    }
  