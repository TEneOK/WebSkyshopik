package model.product;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.UUID;

public class SimpleProduct extends Product {
    private final int price;
    private final UUID id;

    @JsonIgnore
    public SimpleProduct(String name, int price) {
        super(name);
        this.id = UUID.randomUUID();
        if (price <= 0) {
            throw new IllegalArgumentException(
                    "товар " + name + " не соответсвует условиям цены"
            );
        }
        this.price = price;
    }


    @Override
    public int getProductPrice() {
        return price;
    }


    @Override
    public String toString() {
        return getProductName() + ": " + getProductPrice();
    }

    @Override
    public UUID getId() {
        return id;
    }
}
