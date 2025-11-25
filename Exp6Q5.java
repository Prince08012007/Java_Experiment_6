package com.ncu;

abstract class Marks {
 abstract double getPercentage();
}

class A extends Marks {
 private int sub1, sub2, sub3;

 A(int sub1, int sub2, int sub3) {
     this.sub1 = sub1;
     this.sub2 = sub2;
     this.sub3 = sub3;
 }

 @Override
 double getPercentage() {
     double total = sub1 + sub2 + sub3;
     return (total / 300.0) * 100;
 }
}

class B extends Marks {
 private int sub1, sub2, sub3, sub4;

 B(int sub1, int sub2, int sub3, int sub4) {
     this.sub1 = sub1;
     this.sub2 = sub2;
     this.sub3 = sub3;
     this.sub4 = sub4;
 }

 @Override
 double getPercentage() {
     double total = sub1 + sub2 + sub3 + sub4;
     return (total / 400.0) * 100;
 }
}

public class Exp6Q5 {
 public static void main(String[] args) {
     
     A studentA = new A(85, 90, 80);   
     B studentB = new B(75, 80, 70, 85);

     System.out.println("Percentage of Student A: " + studentA.getPercentage() + "%");
     System.out.println("Percentage of Student B: " + studentB.getPercentage() + "%");
 }
}
