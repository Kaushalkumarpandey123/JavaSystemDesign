package org.example.structuralPattern.decoratorPattern;

public class ColdCoffee implements Coffee {

    @Override
    public String getDescription() {
        return "Cold Coffee";
    }

    @Override
    public double getCost() {
        return 200;
    }
}
