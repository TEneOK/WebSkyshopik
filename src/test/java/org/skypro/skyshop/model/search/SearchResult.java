package org.skypro.skyshop.model.search;

import org.skypro.skyshop.model.product.Product;

import java.util.UUID;

public class SearchResult {
    private final UUID id;
    private final Product product;
    private final String contentType;

    public SearchResult(UUID id, Product name, String contentType) {
        this.id = id;
        this.product = name;
        this.contentType = contentType;
    }

    public UUID getId() {
        return id;
    }

    public Product getProduct() {
        return product;
    }

    public String getContentType() {
        return contentType;
    }

    public static SearchResult fromSearchable(Searchable searchable) {
        if (searchable instanceof Product) {
            Product product = (Product) searchable;
            return new SearchResult(
                    searchable.getId(),
                    product,
                    searchable.contentType()
            );
        } else {
            // Обработка других типов Searchable (например, Article)
            throw new IllegalArgumentException("Unsupported Searchable type: " + searchable.getClass());
        }
    }
}