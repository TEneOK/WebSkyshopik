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
        Product product = (Product) searchable;  // безопасно, т.к. Product implements Searchable

        return new SearchResult(
                searchable.getId(),
                product,
                searchable.contentType()
        );
    }
}