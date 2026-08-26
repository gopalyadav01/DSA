package Strings;

import java.sql.SQLOutput;

public class BuiltInMethods {
    public static void main(String[] args) {
        String s = "Gopal yadav";
        System.out.println(s.indexOf('a'));
        System.out.println(s.lastIndexOf('a'));
        System.out.println(s.toLowerCase());
        System.out.println(s.toUpperCase());

        String a= "Harshit";
        System.out.println(a.startsWith("arsh"));
        System.out.println(a.endsWith("hit"));

        if(s.contains("yadav")) System.out.println("yoyo");
    }
}
