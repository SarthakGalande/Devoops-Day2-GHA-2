package org.example;


public class Main {
    public static void main(String args[]){

        Calculate c=new Calculate(2,3);

        System.out.println("Additon: "+c.addition());
        System.out.println("Subtraction: "+c.subtract());
        System.out.println("Multiplication: "+c.multiply());
        System.out.println("Divide: "+c.divide());


    }

}
