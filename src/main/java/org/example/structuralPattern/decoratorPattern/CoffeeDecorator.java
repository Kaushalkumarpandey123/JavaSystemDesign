package org.example.structuralPattern.decoratorPattern;

/*
Important: Java does not require us to make CoffeeDecorator as an abstract class.
    We could make it a normal class. However, making it abstract communicates that it is a base class,
    not intended to be instantiated directly.

CoffeeDecorator is intended to be a base class for concrete decorators such as MilkDecorator and SugarDecorator.

abstract class CoffeeDecorator implements Coffee {
    protected Coffee coffee;
    public CoffeeDecorator(Coffee coffee) {
        this.coffee = coffee;
    }
}

- abstract → Defines a reusable base class that is not directly instantiated.
- protected → Allows child decorators to access the wrapped Coffee object.

private	    Only inside the declaring class
Default	    Same package
protected	Same package and subclasses
public	    Everywhere, subject to class accessibility
 */

abstract class CoffeeDecorator implements Coffee {

    private final Coffee coffee;

    public CoffeeDecorator(Coffee coffee) {
        this.coffee = coffee;
    }

    protected Coffee getCoffee() {
        return coffee;
    }
}


/*
Why?
- private protects the internal field.
- final prevents reassignment after construction.
- protected getter allows subclasses to access the wrapped object.
- The wrapped object reference cannot accidentally be replaced by a subclass.

    Interview takeaway: abstract is a design choice, not a technical requirement here.
    protected is chosen for convenient subclass access,
    but private with a protected getter provides better encapsulation.
 */
