package com.ecom.does.not.follow.liskov.substitution.principle;

public class DigitalProductOld extends ProductOld {
    private String name;

    public DigitalProductOld(String name) {
        this.name = name;
    }
    @Override
    public String getName() {
        System.out.println("Name: " + name);
        return name;
    }
    @Override
    public void ship() {
        throw new UnsupportedOperationException("Cannot ship digital products");
    }
}
