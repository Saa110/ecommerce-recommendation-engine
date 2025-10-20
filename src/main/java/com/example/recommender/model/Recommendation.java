package com.example.recommender.model;

public class Recommendation {
    private Product recommendedProduct;
    private String rationale;

    public Recommendation(Product recommendedProduct, String rationale) {
        this.recommendedProduct = recommendedProduct;
        this.rationale = rationale;
    }

    public Product getRecommendedProduct() {
        return recommendedProduct;
    }

    public void setRecommendedProduct(Product recommendedProduct) {
        this.recommendedProduct = recommendedProduct;
    }

    public String getRationale() {
        return rationale;
    }

    public void setRationale(String rationale) {
        this.rationale = rationale;
    }
}