package com.ecom.follows.liskov.substitution.principle;

public class OrderProcessor {
    public void processOrder(Product product) {
        product.getName();
        if (product instanceof Shippable) {
            ((Shippable) product).ship();
        }
    }
}
