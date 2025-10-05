package StructuralPatterns.Decorator;

interface Pizza{
    String getDescription() ;
    double getCost() ;
}

class MargheritaPizza implements Pizza{
    public String getDescription(){
        return "Margherita Pizza";
    }
    public  double getCost(){
        return 200.0 ;
    }
}

abstract class PizzaDecorator implements Pizza{
    protected Pizza pizza ; // HAS-A pizza
    public PizzaDecorator(Pizza pizza){
        this.pizza = pizza ;
    }
}
class ExtraCheese extends PizzaDecorator{
    public ExtraCheese(Pizza pizza){
        super(pizza) ;
    }
    public String getDescription(){
        return pizza.getDescription() + ", Extra Cheese" ;
    }
    public  double getCost(){
        return pizza.getCost() + 40.0 ;
    }
}

class Olive extends PizzaDecorator{
    public Olive(Pizza pizza){
        super(pizza) ;
    }
    public String getDescription(){
        return pizza.getDescription() + ", Olive" ;
    }
    public  double getCost(){
        return pizza.getCost() + 50.0 ;
    }
}

public class Main {
    public static void main(String[] args) {
        Pizza pizza = new ExtraCheese(new MargheritaPizza()) ;
        System.out.println(pizza.getCost());
        Pizza oliveCheese = new Olive(pizza) ;
        System.out.println(oliveCheese.getDescription() + " " +  oliveCheese.getCost());
    }
}
