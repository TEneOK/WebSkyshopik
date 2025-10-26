package org.skypro.skyshop.model.article;

import com.fasterxml.jackson.annotation.JsonIgnore;
import org.skypro.skyshop.model.search.Searchable;

import java.util.Objects;
import java.util.UUID;

public class Article implements Searchable {
    private String articleTitle;
    private String articleText;
    private final UUID id;

    public Article(String articleTitle, String articleText) {
        this.articleTitle = articleTitle;
        this.articleText = articleText;
        this.id = UUID.randomUUID();
    }

    @JsonIgnore
    @Override
    public String searchTerm() {
        return articleTitle + " " + articleText;
    }

    @JsonIgnore
    @Override
    public String contentType() {
        return "ARTICLE";
    }

    @Override
    public String searchName() {
        return articleTitle;
    }

    @Override
    public String toString() {
        return "Статья: " + articleTitle + "\n" + articleText;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Article article = (Article) o;
        return Objects.equals(articleTitle, article.articleTitle);
    }

    @Override
    public int hashCode() {
        return Objects.hash(articleTitle);
    }

    @Override
    public UUID getId() {
        return id;
    }
}
