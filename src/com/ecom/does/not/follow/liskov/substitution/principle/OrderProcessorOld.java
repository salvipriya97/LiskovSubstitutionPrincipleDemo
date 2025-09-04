package com.ecom.does.not.follow.liskov.substitution.principle;

public class OrderProcessorOld {
    public void processOrder(ProductOld productOld) {
        productOld.getName();
        productOld.ship();
    }
}
