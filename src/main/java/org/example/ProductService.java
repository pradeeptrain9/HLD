package org.example;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class ProductService {
    private static final Map<Integer, Product> DATABASE = new HashMap<>();

    static {
        DATABASE.put(1, new Product(1, "iPhone", 999.99));
        DATABASE.put(2, new Product(2, "MacBook", 1999.99));
        DATABASE.put(3, new Product(3, "iPad", 599.99));
    }

    @Cacheable(value = "products", key = "#id")
    public Product getProductById(int id) {
        simulateSlowService(); // simulating DB delay
        System.out.println("Fetching from DB for id: " + id);
        return DATABASE.get(id);
    }

    private void simulateSlowService() {
        try {
            Thread.sleep(3000L); // simulate delay
        } catch (InterruptedException e) {
            throw new IllegalStateException(e);
        }
    }
}
