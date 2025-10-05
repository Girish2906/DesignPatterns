package SOLID;
//LiskovSubstitution principle states that subtypes should be substitutable for their base types without affecting the correctness of the program
interface Flyable{
    void fly() ;
}

class Bird{
    public void eat(){
        System.out.println("I am eating!");
    }
}

class Sparrow extends Bird implements Flyable{
    public void fly(){
        System.out.println("I am flying");
    }
}
class Penguin extends Bird{

}

public class LiskovSubstitution {
    public static void main(String[] args) {
        Bird sparrow = new Sparrow() ;
        ((Flyable) sparrow).fly() ;
        Bird penguin = new Penguin() ;
        penguin.eat() ;
    }
}
