package com.ncu;

interface X {
    void methodX();
}

interface Y {
    void methodY();
}

interface Z extends X, Y {
    void methodZ();
}

class Demo implements Z {
    public void methodX() {
        System.out.println("Method from X");
    }
    public void methodY() {
        System.out.println("Method from Y");
    }
    public void methodZ() {
        System.out.println("Method from Z");
    }
}

public class Exp6Q1c {
    public static void main(String[] args) {
        Demo obj = new Demo();
        obj.methodX();
        obj.methodY();
        obj.methodZ();
    }
}
