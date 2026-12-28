package org.example.structuralPattern.decoratorPattern;

public class SugarCoffeeDecorator extends CoffeeDecorator {

    public SugarCoffeeDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return getCoffee().getDescription() + " with Sugar";
    }

    @Override
    public double getCost() {
        return getCoffee().getCost() + 10;
    }
}
