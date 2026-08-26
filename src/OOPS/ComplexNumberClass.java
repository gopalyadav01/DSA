package OOPS;
class ComplexNumber {
    int x;
    int y;

    ComplexNumber(int x, int y) {
       this.x=x;
       this.y=y;
    }
    void print(){
        if(y>=0) System.out.println(x + " + " + y+ "i");
        else  System.out.println(x + " - " + (-y)+ "i");
    }

    public void add(ComplexNumber z) {
        x += z.x;
        y += z.y;
    }
    public void multiply(ComplexNumber z) {
        x = x*z.x - y*z.y;
        y = x*z.y + y*z.x;
    }
}
public class ComplexNumberClass {
    public static void main(String[] args) {
        ComplexNumber z1 = new ComplexNumber(2,-5);
        ComplexNumber z2 = new ComplexNumber(2,5);

        z1.print();  z2.print();
      // for add
        z1.add(z2);
        z1.print();  z2.print();
        // for multiply

        z1.multiply(z2);
        z1.print();  z2.print();

    }
}
