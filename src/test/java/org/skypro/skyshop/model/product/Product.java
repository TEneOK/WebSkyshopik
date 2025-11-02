package org.skypro.skyshop.model.product;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.skypro.skyshop.model.search.Searchable;

import java.util.Objects;
import java.util.UUID;

public abstract class Product implements Searchable {
    protected final String name;
    protected UUID id;

    public Product(String name) {
        this.id = UUID.randomUUID();
        if (name.isBlank() || name == null) {
            throw new IllegalArgumentException(
                    "товар " + name + " не соответсвует условиям именования"
            );
        }
        this.name = name;
    }

    public String getProductName() {
        return name;
    }

    public abstract int getProductPrice();

    public boolean isSpecial() {
        return false;
    }

    @JsonIgnore
    @Override
    public String searchTerm() {
        return name;
    }

    @JsonIgnore
    @Override
    public String contentType() {
        return "PRODUCT"; // тип контента
    }

    @Override
    public String searchName() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(searchName(), product.searchName());
    }

    @Override
    public int hashCode() {
        return Objects.hash(searchName());
    }

    @Override
    public UUID getId() {
        return id;
    }

    @Override
    public abstract String toString();
}