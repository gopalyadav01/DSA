package Method;

public class Returntype {
    public static int gopal( int a){
        System.out.println("Hello ");
       if(a>0)  return 5;
       else return 10;
    }
    public static void main(String[] args) {
       int x= gopal(5);
        System.out.println(5+x);
    }
}
