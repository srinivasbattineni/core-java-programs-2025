package com.sriniit.java.structuralpatterens;

interface Coffee {
    double cost();
    String description();
}


class SimpleCoffee implements Coffee {
    @Override
    public double cost() {
        return 5.0;
    }
    @Override
    public String description() {
        return "Simple Coffee";
    }
}



abstract class CoffeeDecorator implements Coffee {
    protected Coffee coffee;
    public CoffeeDecorator(Coffee coffee) {
        this.coffee = coffee;
    }
    @Override
    public double cost() {
        return coffee.cost();
    }
    @Override
    public String description() {
        return coffee.description();
    }
}


class Milk extends CoffeeDecorator {
    public Milk(Coffee coffee) {
        super(coffee);
    }
    @Override
    public double cost() {
        return super.cost() + 1.5;
    }
    @Override
    public String description() {
        return super.description() + ", Milk";
    }
}

class Sugar extends CoffeeDecorator {
    public Sugar(Coffee coffee) {
        super(coffee);
    }
    @Override
    public double cost() {
        return super.cost() + 0.5;
    }
    @Override
    public String description() {
        return super.description() + ", Sugar";
    }
}

public class DecoratorDemo {
    public static void main(String[] args) {
        Coffee coffee = new SimpleCoffee();
        System.out.println(coffee.description() + " = $" + coffee.cost());

        coffee = new Milk(coffee); // add milk
        System.out.println(coffee.description() + " = $" + coffee.cost());

        coffee = new Sugar(coffee); // add sugar
        System.out.println(coffee.description() + " = $" + coffee.cost());
    }
}
