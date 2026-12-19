package org.example;

public class Calculate {

    Integer a;
    Integer b;

    public Calculate(Integer a, Integer b){
        this.a=a;
        this.b=b;
    }

    public int addition(){
        return a+b;
    }

    public int subtract(){
        return a-b;
    }

    public int multiply(){
        return a*b;
    }

    public int divide(){
        if(b==0){
            throw new ArithmeticException("Cannot divide by zero");
        }

        return a/b;


    }
}
