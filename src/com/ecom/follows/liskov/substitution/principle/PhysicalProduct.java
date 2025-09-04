package com.ecom.follows.liskov.substitution.principle;

public class PhysicalProduct implements Product, Shippable{

    private String name;

    public PhysicalProduct(String name) {
        this.name = name;
    }
    @Override
    public String getName() {
        System.out.println("Name: " + name);
        return name;
    }

    @Override
    public void ship() {
        System.out.println("Product shipped..");
    }
}
