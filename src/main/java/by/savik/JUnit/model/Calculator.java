package by.savik.JUnit.model;

public class Calculator {


    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply (int a, int b) {
        return a * b;
    }

    public int divide(int a, int b){
        return a/b;
    }

    public boolean isPositive(int a) {
        return a > 0;
    }

    public boolean isOdd(int a){
        return a % 2 == 0;
    }

    public int power(int a, int b){
        return (int) Math.pow(a, b);
    }
}
