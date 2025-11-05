package com.example.graph;

import java.util.*;

/**
 * Undirected Graph Data Structure
 * 
 * Represents an undirected, connected graph that can contain cycles.
 * Supports operations like adding edges, finding paths, detecting cycles,
 * and traversing the graph.
 * 
 * @param <T> The type of nodes in the graph
 */
public class UndirectedGraph<T> {
    private final Map<T, Set<T>> adjacencyList;
    private final Set<T> nodes;

    /**
     * Constructor for creating a new undirected graph
     */
    public UndirectedGraph() {
        this.adjacencyList = new HashMap<>();
        this.nodes = new HashSet<>();
    }

    /**
     * Add a node to the graph
     * @param node The node to add
     */
    public void addNode(T node) {
        if (!nodes.contains(node)) {
            nodes.add(node);
            adjacencyList.put(node, new HashSet<>());
        }
    }

    /**
     * Add an edge between two nodes (undirected)
     * @param node1 First node
     * @param node2 Second node
     */
    public void addEdge(T node1, T node2) {
        addNode(node1);
        addNode(node2);
        
        adjacencyList.get(node1).add(node2);
        adjacencyList.get(node2).add(node1);
    }

    /**
     * Remove an edge between two nodes
     * @param node1 First node
     * @param node2 Second node
     */
    public void removeEdge(T node1, T node2) {
        if (adjacencyList.containsKey(node1) && adjacencyList.containsKey(node2)) {
            adjacencyList.get(node1).remove(node2);
            adjacencyList.get(node2).remove(node1);
        }
    }

    /**
     * Remove a node and all its edges
     * @param node The node to remove
     */
    public void removeNode(T node) {
        if (!nodes.contains(node)) return;

        // Remove all edges connected to this node
        Set<T> neighbors = adjacencyList.get(node);
        if (neighbors != null) {
            for (T neighbor : neighbors) {
                adjacencyList.get(neighbor).remove(node);
            }
        }

        adjacencyList.remove(node);
        nodes.remove(node);
    }

    /**
     * Check if an edge exists between two nodes
     * @param node1 First node
     * @param node2 Second node
     * @return true if edge exists, false otherwise
     */
    public boolean hasEdge(T node1, T node2) {
        return adjacencyList.containsKey(node1) && 
               adjacencyList.get(node1).contains(node2);
    }

    /**
     * Get all neighbors of a node
     * @param node The node
     * @return Set of neighboring nodes
     */
    public Set<T> getNeighbors(T node) {
        return adjacencyList.getOrDefault(node, new HashSet<>());
    }

    /**
     * Get all nodes in the graph
     * @return Set of all nodes
     */
    public Set<T> getNodes() {
        return new HashSet<>(nodes);
    }

    /**
     * Get the degree of a node (number of edges connected to it)
     * @param node The node
     * @return The degree of the node
     */
    public int getDegree(T node) {
        return adjacencyList.getOrDefault(node, new HashSet<>()).size();
    }

    /**
     * Check if the graph is connected
     * @return true if connected, false otherwise
     */
    public boolean isConnected() {
        if (nodes.isEmpty()) return true;
        
        Set<T> visited = new HashSet<>();
        T startNode = nodes.iterator().next();
        
        dfs(startNode, visited);
        
        return visited.size() == nodes.size();
    }

    /**
     * Find a path between two nodes using DFS
     * @param start Starting node
     * @param end Ending node
     * @return List representing the path, or null if no path exists
     */
    public List<T> findPath(T start, T end) {
        if (!nodes.contains(start) || !nodes.contains(end)) {
            return null;
        }

        Set<T> visited = new HashSet<>();
        List<T> path = new ArrayList<>();
        
        if (dfsPath(start, end, visited, path)) {
            return path;
        }
        
        return null;
    }

    /**
     * Detect if the graph contains cycles
     * @return true if cycles exist, false otherwise
     */
    public boolean hasCycle() {
        if (nodes.isEmpty()) return false;
        
        Set<T> visited = new HashSet<>();
        Set<T> recursionStack = new HashSet<>();
        
        for (T node : nodes) {
            if (!visited.contains(node)) {
                if (detectCycleDFS(node, visited, recursionStack, null)) {
                    return true;
                }
            }
        }
        
        return false;
    }

    /**
     * Get all connected components
     * @return List of connected components (each component is a list of nodes)
     */
    public List<List<T>> getConnectedComponents() {
        Set<T> visited = new HashSet<>();
        List<List<T>> components = new ArrayList<>();
        
        for (T node : nodes) {
            if (!visited.contains(node)) {
                List<T> component = new ArrayList<>();
                dfs(node, visited, component);
                components.add(component);
            }
        }
        
        return components;
    }

    /**
     * Perform Depth-First Search traversal
     * @param start Starting node
     * @param visited Set to track visited nodes
     * @param result Optional list to collect visited nodes
     */
    private void dfs(T start, Set<T> visited, List<T> result) {
        visited.add(start);
        if (result != null) result.add(start);
        
        Set<T> neighbors = adjacencyList.get(start);
        if (neighbors != null) {
            for (T neighbor : neighbors) {
                if (!visited.contains(neighbor)) {
                    dfs(neighbor, visited, result);
                }
            }
        }
    }

    /**
     * Overloaded dfs method without result collection
     */
    private void dfs(T start, Set<T> visited) {
        dfs(start, visited, null);
    }

    /**
     * DFS helper for finding paths
     */
    private boolean dfsPath(T current, T end, Set<T> visited, List<T> path) {
        visited.add(current);
        path.add(current);
        
        if (current.equals(end)) {
            return true;
        }
        
        Set<T> neighbors = adjacencyList.get(current);
        if (neighbors != null) {
            for (T neighbor : neighbors) {
                if (!visited.contains(neighbor)) {
                    if (dfsPath(neighbor, end, visited, path)) {
                        return true;
                    }
                }
            }
        }
        
        path.remove(path.size() - 1);
        return false;
    }

    /**
     * DFS helper for cycle detection
     */
    private boolean detectCycleDFS(T node, Set<T> visited, Set<T> recursionStack, T parent) {
        visited.add(node);
        recursionStack.add(node);
        
        Set<T> neighbors = adjacencyList.get(node);
        if (neighbors != null) {
            for (T neighbor : neighbors) {
                if (!visited.contains(neighbor)) {
                    if (detectCycleDFS(neighbor, visited, recursionStack, node)) {
                        return true;
                    }
                } else if (!neighbor.equals(parent) && recursionStack.contains(neighbor)) {
                    return true;
                }
            }
        }
        
        recursionStack.remove(node);
        return false;
    }

    /**
     * Get string representation of the graph
     * @return String representation
     */
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        result.append("UndirectedGraph:\n");
        
        for (Map.Entry<T, Set<T>> entry : adjacencyList.entrySet()) {
            T node = entry.getKey();
            Set<T> neighbors = entry.getValue();
            result.append(node).append(" -> [");
            
            StringJoiner joiner = new StringJoiner(", ");
            for (T neighbor : neighbors) {
                joiner.add(neighbor.toString());
            }
            result.append(joiner.toString()).append("]\n");
        }
        
        return result.toString();
    }

    /**
     * Get graph statistics
     * @return GraphStats object with graph statistics
     */
    public GraphStats getStats() {
        int edgeCount = adjacencyList.values().stream()
                .mapToInt(Set::size)
                .sum() / 2;
        
        return new GraphStats(
            nodes.size(),
            edgeCount,
            isConnected(),
            hasCycle(),
            getConnectedComponents().size()
        );
    }

    /**
     * Graph statistics data class
     */
    public static class GraphStats {
        public final int nodeCount;
        public final int edgeCount;
        public final boolean isConnected;
        public final boolean hasCycle;
        public final int connectedComponents;

        public GraphStats(int nodeCount, int edgeCount, boolean isConnected, 
                         boolean hasCycle, int connectedComponents) {
            this.nodeCount = nodeCount;
            this.edgeCount = edgeCount;
            this.isConnected = isConnected;
            this.hasCycle = hasCycle;
            this.connectedComponents = connectedComponents;
        }

        @Override
        public String toString() {
            return String.format("GraphStats{nodeCount=%d, edgeCount=%d, isConnected=%s, " +
                               "hasCycle=%s, connectedComponents=%d}",
                               nodeCount, edgeCount, isConnected, hasCycle, connectedComponents);
        }
    }
}


