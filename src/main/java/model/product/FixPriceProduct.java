package model.product;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.UUID;

public class FixPriceProduct extends Product {
    private static final int fixPrice = 59;
    private final UUID id;

    public FixPriceProduct(String name) {
        super(name);
        this.id = UUID.randomUUID();
    }

    @Override
    public String toString() {
        return (name + " : " + "Фиксированная цена " + fixPrice);
    }

    @JsonIgnore
    @Override
    public String searchTerm() {
        return "";
    }

    @JsonIgnore
    @Override
    public String contentType() {
        return "";
    }

    @Override
    public String getStringRepresentation() {
        return "";
    }

    @Override
    public int getProductPrice() {
        return fixPrice;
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

