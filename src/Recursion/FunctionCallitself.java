package Recursion;

public class FunctionCallitself {
    public static void main(String[] args) {
        print(5); // for print n to 1.....
    }
        public static void print(int n){
            if (n==0) return;
            System.out.println(n);
            print(n-1);

        }



//    public static void main(String[] args) {
//        ajay(1);
//    }
//
//    public static void ajay(int n) {
//        if(n==6) return;
//        System.out.println("Priya");
//        ajay(n+1);
//    }
    }
