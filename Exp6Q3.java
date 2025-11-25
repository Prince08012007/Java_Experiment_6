package com.ncu;

abstract class Shape1 {

 abstract void RectangleArea(double length, double breadth);
 abstract void SquareArea(double side);
 abstract void CircleArea(double radius);
}

class Area extends Shape1 {

 @Override
 void RectangleArea(double length, double breadth) {
     double area = length * breadth;
     System.out.println("Area of Rectangle: " + area);
 }

 @Override
 void SquareArea(double side) {
     double area = side * side;
     System.out.println("Area of Square: " + area);
 }

 @Override
 void CircleArea(double radius) {
     double area = Math.PI * radius * radius;
     System.out.println("Area of Circle: " + area);
 }
}

public class Exp6Q3 {
 public static void main(String[] args) {

     Area obj = new Area();

     obj.RectangleArea(10, 5);
     obj.SquareArea(4);
     obj.CircleArea(3);
 }
}


