package org.skypro.skyshop.model.product;

import java.util.UUID;

public class SimpleProduct extends Product {
    private int price;

    public SimpleProduct(String name, int price, UUID id) {
        super(id, name);
        if (price < 0){
            throw new IllegalArgumentException("Цена продукта должна быть строго больше нуля. Передано: " + price);
        }
        this.price = price;
    }
    @Override
    public int getPrice(){
        return price;
    }

    @Override
    public boolean isSpecial() {
        return false;
    }

    @Override
    public String toString() {
        return getName() + ": " + getPrice();
    }
}
