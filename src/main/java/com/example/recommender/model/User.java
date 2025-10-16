package com.example.recommender.model;

import java.util.List;

public class User {
    private String userId;
    private List<String> purchaseHistory;
    private List<String> preferences;
    private List<Integer> ratings;

    public User(String userId) {
        this.userId = userId;
        this.purchaseHistory = new LinkedList<>();
        this.preferences = new LinkedList<>();
        this.ratings = new LinkedList<>();
    }

    public String getUserId() {
        return userId;
    }

    public List<String> getPurchaseHistory() {
        return purchaseHistory;
    }

    public void addPurchase(String productId) {
        purchaseHistory.add(productId);
    }

    public List<String> getPreferences() {
        return preferences;
    }

    public void addPreference(String preference) {
        preferences.add(preference);
    }

    public List<Integer> getRatings() {
        return ratings;
    }

    public void addRating(int rating) {
        ratings.add(rating);
    }

    public void clearPurchaseHistory() {
        purchaseHistory.clear();
    }

    public void clearPreferences() {
        preferences.clear();
    }

    public void clearRatings() {
        ratings.clear();
    }
}