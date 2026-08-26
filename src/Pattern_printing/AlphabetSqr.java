package Pattern_printing;

import java.util.Scanner;

public class AlphabetSqr {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        // for A A A A
        //     B B B B


//        for(int i=1; i<=n;i++){
//            for (int j =1;j<=n;j++){
//                System.out.print((char)(i+64) + " ");
//            }
//            System.out.println();
//        }

        // for a a a a
        //     b b b b
        //     c c c c

//        for(int i=1; i<=n;i++){
//           for (int j =1;j<=n;j++){
//               System.out.print((char)(i+96) + " ");
//            }
//            System.out.println();
//        }


        // FOR a a a a
        //    B B B B


        for (int i = 1; i <= n; i++) {
            char ch = (i % 2 == 0 ? (char)('a'+i) : (char)('A'+i));
                for (int j = 1; j <=n; j++) {

                    System.out.print(ch + " ");
                }
                System.out.println();
            }
        }
    }
