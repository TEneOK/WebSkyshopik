package org.skypro.skyshop.service;

import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.DiscountedProduct;
import org.skypro.skyshop.model.product.FixPriceProduct;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.Searchable;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class StorageService {
    private final Map<UUID, Product> uuidProduct;
    private final Map<UUID, Article> uuidArticle;

    public StorageService() {
        this.uuidProduct = new HashMap<>();
        this.uuidArticle = new HashMap<>();
        fillWithTestData();
    }

    public Optional<Product> getProductById(UUID id) {
        return Optional.ofNullable(uuidProduct.get(id));
    }

    public Collection<Article> getAllArticles() {
        return uuidArticle.values();
    }

    public Collection<Product> getAllProducts() {
        return uuidProduct.values();
    }

    public Collection<Searchable> getAllSearchables() {
        Collection<Searchable> allSearchables = new ArrayList<>();
        allSearchables.addAll(uuidProduct.values());
        allSearchables.addAll(uuidArticle.values());
        return allSearchables;
    }

    private void fillWithTestData() {
        Product product1 = new DiscountedProduct("Яйца", 28, 3);
        uuidProduct.put(product1.getId(), product1);

        Product product2 = new FixPriceProduct("Сыр");
        uuidProduct.put(product2.getId(), product2);

        Product product3 = new SimpleProduct("Молоко", 68);
        uuidProduct.put(product3.getId(), product3);

        Product product4 = new SimpleProduct("Торт", 556);
        uuidProduct.put(product4.getId(), product4);

        Product product5 = new SimpleProduct("Игрушечная Черепашка", 2800);
        uuidProduct.put(product5.getId(), product5);

        Article article1 = new Article("Молочкино", "Поможем выбрать молочный коктейл");
        uuidArticle.put(article1.getId(), article1);

        Article article2 = new Article("Сударь", "Ждём-с вас сударь-с у нас");
        uuidArticle.put(article1.getId(), article1);

        Article article3 = new Article("Электролинксити", "Лучший магазин техники с огромным ассортиментом техники");
        uuidArticle.put(article1.getId(), article1);
    }
}