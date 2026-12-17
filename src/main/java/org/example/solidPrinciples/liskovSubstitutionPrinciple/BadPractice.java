package org.example.solidPrinciples.liskovSubstitutionPrinciple;

public class BadPractice {
    // Here child class (Ostrich) can not be changed by paarent class (Bird)
    // because its breaking the behaviour of fly
    public static void main(String[] args) {
        Bird bird = new Bird();
        Bird ostrich = new Ostrich();
       // ostrich.fly(); //  Its breaking the behaviour of fly

        Bird parrot = new Parrot();
        parrot.fly();
      //  parrot.sound();  can't access this sound method through Bird reference

        Parrot parrot2 = new Parrot();
        parrot2.sound();
    }
}

class Bird {
    void fly() {}
}

class Ostrich extends Bird {
    void fly() {
        throw new UnsupportedOperationException("Can't fly");
    }
}

class Parrot extends Bird {
    void fly() {
        System.out.println("Parrot fly");
    }
    void sound() {
        System.out.println("Parrot sound");
    }
}
