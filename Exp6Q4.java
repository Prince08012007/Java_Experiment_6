package com.ncu;

abstract class Bank {
 
 abstract void getBalance();
}

class BankA extends Bank {
 @Override
 void getBalance() {
     System.out.println("Balance in Bank A: $100");
 }
}

class BankB extends Bank {
 @Override
 void getBalance() {
     System.out.println("Balance in Bank B: $150");
 }
}

class BankC extends Bank {
 @Override
 void getBalance() {
     System.out.println("Balance in Bank C: $200");
 }
}

public class Exp6Q4 {
 public static void main(String[] args) {
   
     Bank a = new BankA();
     Bank b = new BankB();
     Bank c = new BankC();

     a.getBalance();
     b.getBalance();
     c.getBalance();
 }
}
