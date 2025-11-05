package com.example.graph;

import java.util.*;

/**
 * Factory class for creating UndirectedGraph instances from various input formats
 */
public class GraphFactory {

    /**
     * Create a graph from an array of edge pairs
     * @param edges List of edge pairs where each pair is represented as a List with two elements
     * @param <T> The type of nodes in the graph
     * @return New UndirectedGraph instance
     */
    public static <T> UndirectedGraph<T> createGraphFromEdges(List<List<T>> edges) {
        UndirectedGraph<T> graph = new UndirectedGraph<>();
        
        for (List<T> edge : edges) {
            if (edge.size() != 2) {
                throw new IllegalArgumentException("Each edge must contain exactly 2 nodes");
            }
            graph.addEdge(edge.get(0), edge.get(1));
        }
        
        return graph;
    }

    /**
     * Create a graph from an array of edge pairs (varargs version)
     * @param edges Array of edge pairs where each edge is represented as a List with two elements
     * @param <T> The type of nodes in the graph
     * @return New UndirectedGraph instance
     */
    @SafeVarargs
    public static <T> UndirectedGraph<T> createGraphFromEdges(List<T>... edges) {
        return createGraphFromEdges(Arrays.asList(edges));
    }

    /**
     * Create a graph from adjacency list representation using Map
     * @param adjacencyList Map representing adjacency list
     * @param <T> The type of nodes in the graph
     * @return New UndirectedGraph instance
     */
    public static <T> UndirectedGraph<T> createGraphFromAdjacencyList(Map<T, List<T>> adjacencyList) {
        UndirectedGraph<T> graph = new UndirectedGraph<>();
        
        for (Map.Entry<T, List<T>> entry : adjacencyList.entrySet()) {
            T node = entry.getKey();
            List<T> neighbors = entry.getValue();
            
            graph.addNode(node);
            for (T neighbor : neighbors) {
                graph.addEdge(node, neighbor);
            }
        }
        
        return graph;
    }

    /**
     * Create a graph from adjacency list representation using nested Lists
     * @param adjacencyList List of adjacency entries where each entry is [node, neighbor1, neighbor2, ...]
     * @param <T> The type of nodes in the graph
     * @return New UndirectedGraph instance
     */
    public static <T> UndirectedGraph<T> createGraphFromAdjacencyList(List<List<T>> adjacencyList) {
        UndirectedGraph<T> graph = new UndirectedGraph<>();
        
        for (List<T> entry : adjacencyList) {
            if (entry.isEmpty()) continue;
            
            T node = entry.get(0);
            graph.addNode(node);
            
            for (int i = 1; i < entry.size(); i++) {
                T neighbor = entry.get(i);
                graph.addEdge(node, neighbor);
            }
        }
        
        return graph;
    }

    /**
     * Create a graph from a string representation
     * Format: "A-B,B-C,C-D" where each pair represents an edge
     * @param edgeString String representation of edges
     * @return New UndirectedGraph instance with String nodes
     */
    public static UndirectedGraph<String> createGraphFromString(String edgeString) {
        UndirectedGraph<String> graph = new UndirectedGraph<>();
        
        if (edgeString == null || edgeString.trim().isEmpty()) {
            return graph;
        }
        
        String[] edges = edgeString.split(",");
        for (String edge : edges) {
            edge = edge.trim();
            String[] nodes = edge.split("-");
            if (nodes.length == 2) {
                graph.addEdge(nodes[0].trim(), nodes[1].trim());
            }
        }
        
        return graph;
    }

    /**
     * Create a complete graph (every node connected to every other node)
     * @param nodes List of nodes to include in the complete graph
     * @param <T> The type of nodes in the graph
     * @return New UndirectedGraph instance representing a complete graph
     */
    public static <T> UndirectedGraph<T> createCompleteGraph(List<T> nodes) {
        UndirectedGraph<T> graph = new UndirectedGraph<>();
        
        for (T node : nodes) {
            graph.addNode(node);
        }
        
        List<T> nodeList = new ArrayList<>(nodes);
        for (int i = 0; i < nodeList.size(); i++) {
            for (int j = i + 1; j < nodeList.size(); j++) {
                graph.addEdge(nodeList.get(i), nodeList.get(j));
            }
        }
        
        return graph;
    }

    /**
     * Create a path graph (linear chain of nodes)
     * @param nodes List of nodes in order to create the path
     * @param <T> The type of nodes in the graph
     * @return New UndirectedGraph instance representing a path graph
     */
    public static <T> UndirectedGraph<T> createPathGraph(List<T> nodes) {
        UndirectedGraph<T> graph = new UndirectedGraph<>();
        
        if (nodes.isEmpty()) return graph;
        
        for (int i = 0; i < nodes.size() - 1; i++) {
            graph.addEdge(nodes.get(i), nodes.get(i + 1));
        }
        
        return graph;
    }

    /**
     * Create a cycle graph (circular chain of nodes)
     * @param nodes List of nodes in order to create the cycle
     * @param <T> The type of nodes in the graph
     * @return New UndirectedGraph instance representing a cycle graph
     */
    public static <T> UndirectedGraph<T> createCycleGraph(List<T> nodes) {
        UndirectedGraph<T> graph = createPathGraph(nodes);
        
        if (nodes.size() > 2) {
            // Connect the last node to the first to complete the cycle
            graph.addEdge(nodes.get(nodes.size() - 1), nodes.get(0));
        }
        
        return graph;
    }

    /**
     * Create a star graph (one central node connected to all others)
     * @param center The center node
     * @param leaves List of leaf nodes
     * @param <T> The type of nodes in the graph
     * @return New UndirectedGraph instance representing a star graph
     */
    public static <T> UndirectedGraph<T> createStarGraph(T center, List<T> leaves) {
        UndirectedGraph<T> graph = new UndirectedGraph<>();
        
        for (T leaf : leaves) {
            graph.addEdge(center, leaf);
        }
        
        return graph;
    }
}


