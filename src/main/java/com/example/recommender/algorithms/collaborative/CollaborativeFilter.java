package com.example.recommender.algorithms.collaborative;

import com.example.recommender.model.User;
import com.example.recommender.model.Product;
import com.example.recommender.datastore.UserDao;
import com.example.recommender.datastore.ProductDao;

import java.util.*;

public class CollaborativeFilter {

    private UserDao userDao;
    private ProductDao productDao;

    public CollaborativeFilter(UserDao userDao, ProductDao productDao) {
        this.userDao = userDao;
        this.productDao = productDao;
    }

    public List<Product> recommendProducts(User user) {
        Map<User, Set<Product>> userProductMap = getUserProductMap();
        Map<Product, Integer> productScores = new HashMap<>();

        for (Map.Entry<User, Set<Product>> entry : userProductMap.entrySet()) {
            User otherUser = entry.getKey();
            Set<Product> products = entry.getValue();

            if (!otherUser.equals(user)) {
                int similarityScore = calculateSimilarity(user, otherUser);
                for (Product product : products) {
                    productScores.put(product, productScores.getOrDefault(product, 0) + similarityScore);
                }
            }
        }

        return getTopNRecommendations(productScores, 10);
    }

    private Map<User, Set<Product>> getUserProductMap() {
        Map<User, Set<Product>> userProductMap = new HashMap<>();
        List<User> users = userDao.getAllUsers();

        for (User user : users) {
            Set<Product> purchasedProducts = user.getPurchaseHistory();
            userProductMap.put(user, purchasedProducts);
        }

        return userProductMap;
    }

    private int calculateSimilarity(User user1, User user2) {
        Set<Product> user1Products = user1.getPurchaseHistory();
        Set<Product> user2Products = user2.getPurchaseHistory();
        Set<Product> intersection = new HashSet<>(user1Products);
        intersection.retainAll(user2Products);
        return intersection.size();
    }

    private List<Product> getTopNRecommendations(Map<Product, Integer> productScores, int n) {
        PriorityQueue<Map.Entry<Product, Integer>> priorityQueue = new PriorityQueue<>(
                Map.Entry.comparingByValue()
        );

        for (Map.Entry<Product, Integer> entry : productScores.entrySet()) {
            priorityQueue.offer(entry);
            if (priorityQueue.size() > n) {
                priorityQueue.poll();
            }
        }

        List<Product> topProducts = new ArrayList<>();
        while (!priorityQueue.isEmpty()) {
            topProducts.add(priorityQueue.poll().getKey());
        }
        Collections.reverse(topProducts);
        return topProducts;
    }
}