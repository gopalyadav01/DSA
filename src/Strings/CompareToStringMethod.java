package Strings;

public class CompareToStringMethod {
    public static void main(String[] args) {
        String a = "Harsh";
        String b = "Harsh";
        String c = "Harmeet";// M N O P Q R S  s-m= 6
        String d = "Harshita";
        System.out.println(a.compareTo(b));
        System.out.println(a.compareTo(c));
        System.out.println(d.compareTo(a)); // as more words return that count as it

    }
}
