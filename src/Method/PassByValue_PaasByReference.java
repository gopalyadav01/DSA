package Method;

public class PassByValue_PaasByReference {
    public static void Gopal(int n){
        n=10;
    }
    public static void main(String[] args) {

        int n=6;
        System.out.println(n);
        Gopal(n);
        System.out.println(n);
    }
}
