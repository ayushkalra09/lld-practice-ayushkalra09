package StructuralPatterns.DecoratorPattern.Solution;

public class PizzaApp {
    public static void main(String[] args) {
        //Basic Pizza
        Pizza pizza = new BasicPizza();
        //Add Cheese
        pizza = new CheeseDecorator(pizza);
        //Add Olives
        pizza = new OliveDecorator(pizza);

        System.out.println(pizza.getDescription());
        System.out.println(pizza.getCost());

        //Add mushrooms
        pizza = new MushroomDecorator(pizza);

        System.out.println(pizza.getDescription());
        System.out.println(pizza.getCost());
    }
}
