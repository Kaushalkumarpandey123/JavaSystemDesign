package org.example.practice;

class A {
    int c = 30;
}

class B extends A {
    int c = 20;
    public void read(){
        System.out.println("read method.");
    }
}

public class Practice {
    public static void main(String[] args) {
        B a = new B();
        System.out.println(a.c);
    }
}
