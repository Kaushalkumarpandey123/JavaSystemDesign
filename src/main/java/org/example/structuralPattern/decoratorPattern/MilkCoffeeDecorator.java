package org.example.structuralPattern.decoratorPattern;

public class MilkCoffeeDecorator extends CoffeeDecorator {

    public MilkCoffeeDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return getCoffee().getDescription() + " with milk";
    }

    @Override
    public double getCost() {
        return getCoffee().getCost() + 20;
    }
}
