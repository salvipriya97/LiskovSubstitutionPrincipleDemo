package com.ecom.follows.liskov.substitution.principle;

public class DigitalProduct implements Product{
    private String name;

    public DigitalProduct(String name) {
        this.name = name;
    }
    @Override
    public String getName() {
        System.out.println("Name: " + name);
        return name;
    }
}
