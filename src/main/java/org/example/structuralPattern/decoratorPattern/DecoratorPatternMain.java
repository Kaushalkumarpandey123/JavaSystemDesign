package org.example.structuralPattern.decoratorPattern;

/*
    The Decorator Design Pattern is a Structural Design Pattern that allows us to add
    new functionality to an existing object dynamically, without modifying its original class.

    In simple words:
        Decorator means wrapping an existing object with another object to add extra features.
*/

public class DecoratorPatternMain {

    public static void main(String[] args) {

        Coffee coffee1 = new SugarCoffeeDecorator(new MilkCoffeeDecorator(new BasicCoffee()));
        System.out.println(coffee1.getDescription() + " cost: " + coffee1.getCost());

        Coffee coffee2 = new ColdCoffee();
        coffee2 = new MilkCoffeeDecorator(coffee2);
        coffee2 = new SugarCoffeeDecorator(coffee2);
        coffee2 = new MilkCoffeeDecorator(coffee2);
        System.out.println(coffee2.getDescription() + " cost: " + coffee2.getCost());

    }
}
