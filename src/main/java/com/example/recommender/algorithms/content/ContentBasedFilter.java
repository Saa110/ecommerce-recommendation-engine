package com.example.recommender.algorithms.content;

import com.example.recommender.model.Product;
import com.example.recommender.model.User;
import java.util.List;
import java.util.ArrayList;

public class ContentBasedFilter {

    private List<Product> productCatalog;

    public ContentBasedFilter(List<Product> productCatalog) {
        this.productCatalog = productCatalog;
    }

    public List<Product> recommendProducts(User user) {
        List<Product> recommendedProducts = new ArrayList<>();
        List<Product> purchasedProducts = user.getPurchaseHistory();

        for (Product purchasedProduct : purchasedProducts) {
            for (Product product : productCatalog) {
                if (!purchasedProducts.contains(product) && isSimilar(purchasedProduct, product)) {
                    recommendedProducts.add(product);
                }
            }
        }
        return recommendedProducts;
    }

    private boolean isSimilar(Product product1, Product product2) {
        // Implement similarity logic based on product attributes
        return product1.getCategory().equals(product2.getCategory());
    }
}