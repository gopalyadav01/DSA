package OOPS;
class Pokemon{
    int power;
    String type;
    Pokemon(String type, int power){
        this.power = power;
        this.type = type;
    }
    Pokemon(){

    }
    void print(){
        System.out.println(this.power + " " + this.type);
    }
}
class LegendaryPokemon extends Pokemon{
    String ability;
}
public class Inheritance {
    public static void main(String[] args) {

    }
}
