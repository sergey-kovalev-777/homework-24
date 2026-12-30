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
import java.util.Optional;
import java.util.UUID;

@Service
public class StorageService {

    private final Map<UUID, Product> products;
    private final Map<UUID, Article> articles;

    public Optional<Product> getProductById(UUID id) {
        return Optional.ofNullable(products.get(id));
    }

    public StorageService() {
        this.products = new HashMap<>();
        this.articles = new HashMap<>();
        addTestProducts();
        addTestArticles();
    }

    private void addTestProducts() {
        UUID smartphoneId = UUID.randomUUID();
        products.put(smartphoneId, new SimpleProduct(smartphoneId, "Смартфон Galaxy", 29990));

        UUID laptopId = UUID.randomUUID();
        products.put(laptopId, new DiscountedProduct(laptopId, "Ноутбук Pro", 89990, 15));

        UUID headphonesId = UUID.randomUUID();
        products.put(headphonesId, new FixPriceProduct(headphonesId, "Наушники Basic"));

        UUID ebookId = UUID.randomUUID();
        products.put(ebookId, new SimpleProduct(ebookId, "Электронная книга", 7990));
    }

    private void addTestArticles() {
        UUID smartphoneArticleId = UUID.randomUUID();
        articles.put(smartphoneArticleId, new Article(smartphoneArticleId,
                "Как выбрать смартфон",
                "В этой статье расскажем про камеры, процессоры и автономность."));

        UUID headphonesArticleId = UUID.randomUUID();
        articles.put(headphonesArticleId, new Article(headphonesArticleId,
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
