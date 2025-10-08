package com.example;

class Calculator
{
    int add(int a , int b)
    {
        return a + b;
    }
    int add(int a, int b, int c)
    {
        return a+b+c;
    }
    double add(double a, double b, double c)
    {
        return a+b+c;
    }
}
public class Function_Overloading {
    public static void main(String args[])
    {
        Calculator c = new Calculator();
        System.out.println(c.add(5,6));
        System.out.println(c.add(5,6,7));
        System.out.println(c.add(5.2,6.5,9.0));

    }
}
