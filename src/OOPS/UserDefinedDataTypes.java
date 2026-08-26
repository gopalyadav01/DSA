package OOPS;

public class UserDefinedDataTypes {
    public static class Student{
        String name;
        int rollno;
        double cgpa;
    }
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "GOPAL";
        s1.rollno= 82;
        s1.cgpa= 7.3;

        Student s2 = new Student();
        s2.name = " raju";
        s2.rollno= 20;
        s2.cgpa= 7.1;

        System.out.print(s1.name +" "+ s1.cgpa+" "+ s2.name);
    }
}
