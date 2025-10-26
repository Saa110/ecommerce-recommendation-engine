package com.example.recommender.api.servlet;

import com.example.recommender.service.RecommendationService;
import com.example.recommender.model.Recommendation;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/recommend")
public class RecommenderServlet extends HttpServlet {

    private RecommendationService recommendationService;

    @Override
    public void init() throws ServletException {
        recommendationService = new RecommendationService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String userId = request.getParameter("userId");
        List<Recommendation> recommendations = recommendationService.getRecommendations(userId);
        
        request.setAttribute("recommendations", recommendations);
        request.getRequestDispatcher("/WEB-INF/views/recommendations.jsp").forward(request, response);
    }

    @Override
    public void destroy() {
        // Cleanup resources if needed
    }
}