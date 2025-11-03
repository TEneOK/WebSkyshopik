package org.skypro.skyshop.model.search;

import java.util.UUID;

public interface Searchable {
    String searchTerm();

    String contentType();

    String searchName();

    UUID getId();

    default String getStringRepresentation() {
        return searchName() + " — " + contentType();
    }
}