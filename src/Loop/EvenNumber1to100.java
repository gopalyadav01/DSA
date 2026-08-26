package Loop;

import java.util.Scanner;

public class EvenNumber1to100 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        for (int i = 1; i <= 100; i++) {
            if (i % 3 == 0) {
                System.out.print(i + " ");
            }
        }

        // for odd num
        // (i%2!=0)
    }
}

