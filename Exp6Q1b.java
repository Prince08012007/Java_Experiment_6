package com.ncu;
interface Living {
    void breathe();
}

interface Human extends Living {
    void speak();
}

class Person implements Human {
    public void breathe() {
        System.out.println("Person breathes air");
    }
    public void speak() {
        System.out.println("Person speaks words");
    }
}

public class Exp6Q1b{
    public static void main(String[] args) {
        Person p = new Person();
        p.breathe();
        p.speak();
    }
}