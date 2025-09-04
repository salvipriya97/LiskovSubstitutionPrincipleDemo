package com.ecom.does.not.follow.liskov.substitution.principle;

public class PhysicalProductOld extends ProductOld {
    private String name;

    public PhysicalProductOld(String name) {
        this.name = name;
    }
    @Override
    public String getName() {
        System.out.println("Name: " + name);
        return name;
    }
    @Override
    public void ship() {
        System.out.println("Shipping physical product..");
    }
}
