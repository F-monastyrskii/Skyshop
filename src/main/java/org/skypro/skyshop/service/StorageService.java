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
    private final Map<UUID, Product> availableProducts;
    private final Map<UUID, Article> availableArticles;

    public StorageService(Map<UUID, Product> availableProducts, Map<UUID, Article> availableArticles) {
        this.availableProducts = new HashMap<>();
        this.availableArticles = new HashMap<>();
        this.createTestData();
    }

    public Collection<Product> getAllProducts() {
        return new ArrayList<>(availableProducts.values());
    }

    public Optional<Product> getProductById(UUID id) {
        return Optional.ofNullable(availableProducts.get(id));
    }


    public Collection<Article> getAllArticles() {
        return new ArrayList<>(availableArticles.values());
    }

    public Collection <Searchable> getSearchableItems(){
        List<Searchable> searchableItems = new ArrayList<>();
        searchableItems.addAll(this.availableProducts.values());
        searchableItems.addAll(this.availableArticles.values());
        return searchableItems;
    }



    private void createTestData() {
        Product apple = new DiscountedProduct( "Яблоко", 50, 50, UUID.randomUUID());
        Product bread = new DiscountedProduct("Хлеб",40,10, UUID.randomUUID());
        Product milk = new FixPriceProduct("Молоко",UUID.randomUUID());
        Product cheese = new SimpleProduct("Сыр", 200, UUID.randomUUID());
        Product butter = new SimpleProduct("Масло", 120,UUID.randomUUID());
        Product juice = new SimpleProduct("Сок", 90, UUID.randomUUID());
        Article article1 = new Article("Польза яблок", "Яблоки очень полезны для здоровья",UUID.randomUUID());
        Article article2 = new Article("Вред хлебобулочных изделий", "От хлебобулочных изделий толстеют",UUID.randomUUID());
        Article article3 = new Article("Молочные продукты", "Молоко и кисломолочные продукты очень полезны для пищеварения",UUID.randomUUID());
        this.availableProducts.put(apple.getId(), apple);
        this.availableProducts.put(bread.getId(), bread);
        this.availableProducts.put(milk.getId(),milk);
        this.availableProducts.put(cheese.getId(),cheese);
        this.availableProducts.put(butter.getId(),butter);
        this.availableProducts.put(juice.getId(),juice);
        this.availableArticles.put(article1.getId(),article1);
        this.availableArticles.put(article2.getId(),article2);
        this.availableArticles.put(article3.getId(),article3);
    }

}
