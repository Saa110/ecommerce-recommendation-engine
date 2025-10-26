package com.example.recommender.algorithms.hybrid;

import com.example.recommender.algorithms.collaborative.CollaborativeFilter;
import com.example.recommender.algorithms.content.ContentBasedFilter;
import com.example.recommender.model.Product;
import com.example.recommender.model.User;
import java.util.List;

public class HybridRecommender {

    private CollaborativeFilter collaborativeFilter;
    private ContentBasedFilter contentBasedFilter;

    public HybridRecommender(CollaborativeFilter collaborativeFilter, ContentBasedFilter contentBasedFilter) {
        this.collaborativeFilter = collaborativeFilter;
        this.contentBasedFilter = contentBasedFilter;
    }

    public List<Product> recommendProducts(User user) {
        List<Product> collaborativeRecommendations = collaborativeFilter.recommendProducts(user);
        List<Product> contentRecommendations = contentBasedFilter.recommendProducts(user);

        return combineRecommendations(collaborativeRecommendations, contentRecommendations);
    }

    private List<Product> combineRecommendations(List<Product> collaborative, List<Product> content) {
        // Implement logic to combine and rank recommendations from both filters
        // This could involve merging lists and removing duplicates, then sorting by relevance
        // For simplicity, returning collaborative recommendations for now
        return collaborative; 
    }
}