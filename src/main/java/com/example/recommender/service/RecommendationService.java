package com.example.recommender.service;

import com.example.recommender.datastore.UserDao;
import com.example.recommender.datastore.ProductDao;
import com.example.recommender.algorithms.collaborative.CollaborativeFilter;
import com.example.recommender.algorithms.content.ContentBasedFilter;
import com.example.recommender.algorithms.hybrid.HybridRecommender;
import com.example.recommender.model.User;
import com.example.recommender.model.Product;
import com.example.recommender.model.Recommendation;

import java.util.List;

public class RecommendationService {

    private UserDao userDao;
    private ProductDao productDao;
    private CollaborativeFilter collaborativeFilter;
    private ContentBasedFilter contentBasedFilter;
    private HybridRecommender hybridRecommender;

    public RecommendationService(UserDao userDao, ProductDao productDao) {
        this.userDao = userDao;
        this.productDao = productDao;
        this.collaborativeFilter = new CollaborativeFilter(userDao);
        this.contentBasedFilter = new ContentBasedFilter(productDao);
        this.hybridRecommender = new HybridRecommender(collaborativeFilter, contentBasedFilter);
    }

    public List<Recommendation> getRecommendations(User user) {
        return hybridRecommender.recommend(user);
    }

    public void updateUserPreferences(User user) {
        userDao.updateUser(user);
    }

    public List<Product> searchProducts(String query) {
        return productDao.searchProducts(query);
    }
}