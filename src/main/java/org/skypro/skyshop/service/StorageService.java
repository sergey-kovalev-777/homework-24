package org.skypro.skyshop.service;

import org.skypro.skyshop.model.article.Article;
import org.skypro.skyshop.model.product.DiscountedProduct;
import org.skypro.skyshop.model.product.FixPriceProduct;
import org.skypro.skyshop.model.product.Product;
import org.skypro.skyshop.model.product.SimpleProduct;
import org.skypro.skyshop.model.search.Searchable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class StorageService {

    private final Map<UUID, Product> products;
    private final Map<UUID, Article> articles;

    public StorageService() {
        this.products = new HashMap<>();
        this.articles = new HashMap<>();
        addTestProducts();
        addTestArticles();
    }

    private void addTestProducts() {
        products.put(UUID.randomUUID(), new SimpleProduct(UUID.randomUUID(), "Смартфон Galaxy", 29990));
        products.put(UUID.randomUUID(), new DiscountedProduct(UUID.randomUUID(), "Ноутбук Pro", 89990, 15));
        products.put(UUID.randomUUID(), new FixPriceProduct(UUID.randomUUID(), "Наушники Basic"));
        products.put(UUID.randomUUID(), new SimpleProduct(UUID.randomUUID(), "Электронная книга", 7990));
    }

    private void addTestArticles() {
        articles.put(UUID.randomUUID(), new Article(UUID.randomUUID(),
                "Как выбрать смартфон",
                "В этой статье расскажем про камеры, процессоры и автономность."));
        articles.put(UUID.randomUUID(), new Article(UUID.randomUUID(),
                "Обзор наушников",
                "Сравниваем беспроводные модели разного ценового диапазона."));
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(products.values());
    }

    public List<Article> getAllArticles() {
        return new ArrayList<>(articles.values());
    }

    public List<Searchable> getAllSearchables() {
        List<Searchable> result = new ArrayList<>();
        result.addAll(products.values());
        result.addAll(articles.values());
        return result;
    }
}
