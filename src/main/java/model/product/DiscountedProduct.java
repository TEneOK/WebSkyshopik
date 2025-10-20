package model.product;

import java.util.UUID;

public class DiscountedProduct  extends Product {
    private final int price;
    private final int discount;
    private final UUID id;

    public DiscountedProduct(String name, int price, int discount) {
        super(name);
        this.id = UUID.randomUUID();

        if (price <= 0) {
            throw new IllegalArgumentException(
                    "товар " + name + " не соответсвует условиям цены"
            );
        }

        if (discount < 0 || discount > 100) {
            throw new IllegalArgumentException(
                    "товар " + name + " не соответсвует условиям скидок"
            );
        }

        this.price = price;
        this.discount = discount;
    }

    @Override
    public String toString() {
        int discountedPrice = getProductPrice() * (100 - discount) / 100;
        return getProductName() + ": " + discountedPrice + " (" + discount + "%)";
    }

    @Override
    public int getProductPrice() {
        return price - discount;
    }

    @Override
    public boolean isSpecial() {
        return true;
    }

    @Override
    public UUID getId() {
        return id;
    }

}
