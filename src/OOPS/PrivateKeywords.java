package OOPS;

class Students{
    String name;
    private int rno;
    double cgpa;
}
public class PrivateKeywords {
    public static void main(String[] args) {

        Students s1 = new Students();
        s1.cgpa = 7.4;
        s1.name = " Gopal";
        System.out.println(s1.name);
    }
}
