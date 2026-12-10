package com.training.solid_principles;

class Bird{
    public void eat(){
        System.out.println("Bird is eating...");
    }
}

class Sparrow extends Bird{
    @Override
    public void eat() {
        System.out.println("Sparrow is eating");
    }
}


public class LiskovSubstitutionPrinciple {

    /**
     * A child class should be replaceable with its parent class without breaking the application expected behaviour!
     */

    public static void main(String[] args) {

        Bird sparrow = new Sparrow();
        sparrow.eat();

    }

}
