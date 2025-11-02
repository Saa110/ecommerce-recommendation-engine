package com.example.recommender.structures;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Graph {
    private Map<Integer, Set<Integer>> adjacencyList;

    public Graph() {
        this.adjacencyList = new HashMap<>();
    }

    public void addVertex(int userId) {
        adjacencyList.putIfAbsent(userId, new HashSet<>());
    }

    public void addEdge(int userId1, int userId2) {
        addVertex(userId1);
        addVertex(userId2);
        adjacencyList.get(userId1).add(userId2);
        adjacencyList.get(userId2).add(userId1);
    }

    public Set<Integer> getNeighbors(int userId) {
        return adjacencyList.getOrDefault(userId, new HashSet<>());
    }

    public void removeEdge(int userId1, int userId2) {
        Set<Integer> user1Neighbors = adjacencyList.get(userId1);
        Set<Integer> user2Neighbors = adjacencyList.get(userId2);
        if (user1Neighbors != null) {
            user1Neighbors.remove(userId2);
        }
        if (user2Neighbors != null) {
            user2Neighbors.remove(userId1);
        }
    }

    public void removeVertex(int userId) {
        adjacencyList.remove(userId);
        for (Set<Integer> neighbors : adjacencyList.values()) {
            neighbors.remove(userId);
        }
    }

    public void clear() {
        adjacencyList.clear();
    }
}