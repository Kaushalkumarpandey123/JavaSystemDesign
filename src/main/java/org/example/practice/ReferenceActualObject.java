package org.example.practice;

class A {
    int c = 30;
    public void read(){
        System.out.println("read method inside A");
    }
}

class B extends A {
    int c = 20;
    public void read(){
        System.out.println("read method inside B.");
    }
}

public class ReferenceActualObject {
    public static void main(String[] args) {

        A a = new A();
        System.out.println(a.c);
        a.read();


        B b = new B();
        System.out.println(b.c);
        b.read();

        A c = new B();
        System.out.println(c.c);
        c.read();

        /*
            - c.c → 30, because variables are resolved using reference type.
            - c.read() → B read, because overridden methods use runtime polymorphism.
        */

    }
}
