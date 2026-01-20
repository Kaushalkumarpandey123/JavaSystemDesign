package org.example.thread;

public class Animal {
    void sound(){

    }
    void run(){

    }
}

class Dog extends Animal{
    void sound(){

    }
}

class Cat extends Animal{
    void sound(){

    }
}

class AnimalService{
    Animal animal;
    AnimalService(Animal animal) {
        this.animal = animal;
    }
}

class Main{
    public static void main(String[] args) {
        Animal animal = new Cat();
        Dog animal2 = new Dog();
        animal.sound();
        animal.sound();
        animal2.run();

        AnimalService animalService = new AnimalService(animal);
        AnimalService animalService2 = new AnimalService(animal2);
    }
}


