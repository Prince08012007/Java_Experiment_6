package com.ncu;
class Animal {
    void eat() {
        System.out.println("Animal eats food");
    }
}

interface Pet {
    void play();
}
interface Wild {
    void hunt();
}

class Dog extends Animal implements Pet, Wild {
    public void play() {
        System.out.println("Dog loves to play");
    }
    public void hunt() {
        System.out.println("Dog can hunt");
    }
}

public class Exp6Q1a {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.eat();    
        d.play();   
        d.hunt();   
    }
}
