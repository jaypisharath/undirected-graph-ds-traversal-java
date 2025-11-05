package com.example.graph.examples;

import com.example.graph.GraphFactory;
import com.example.graph.UndirectedGraph;

import java.util.*;

/**
 * Simple Example: Undirected Graph from Edge Pairs
 * 
 * This demonstrates the core functionality:
 * - Data structure for undirected, connected graph
 * - Can contain cycles
 * - Input: array of pairs of nodes (order doesn't matter)
 */
public class GraphExamples {

    public static void main(String[] args) {
        System.out.println("🚀 Undirected Graph Data Structure Examples");
        System.out.println("==========================================\n");

        example1_SimpleConnectedGraphWithCycle();
        example2_GraphWithMultipleCycles();
        example3_NetworkLikeGraph();
        example4_OrderIndependence();
        example5_GraphStatistics();
        example6_PathFindingDemonstration();
        example7_DisconnectedGraph();
    }

    /**
     * Example 1: Simple connected graph with cycle
     */
    public static void example1_SimpleConnectedGraphWithCycle() {
        System.out.println("=== Simple Connected Graph with Cycle ===");

        List<List<String>> edges = Arrays.asList(
            Arrays.asList("A", "B"),
            Arrays.asList("B", "C"),
            Arrays.asList("C", "D"),
            Arrays.asList("D", "A"), // This creates a cycle: A-B-C-D-A
            Arrays.asList("B", "E")
        );

        UndirectedGraph<String> graph = GraphFactory.createGraphFromEdges(edges);

        System.out.println("Graph structure:");
        System.out.println(graph.toString());

        System.out.println("\nPath from A to E: " + graph.findPath("A", "E"));
        System.out.println("Has cycle? " + graph.hasCycle());
        System.out.println("Is connected? " + graph.isConnected());
        System.out.println();
    }

    /**
     * Example 2: Graph with multiple cycles
     */
    public static void example2_GraphWithMultipleCycles() {
        System.out.println("=== Graph with Multiple Cycles ===");

        List<List<String>> edges = Arrays.asList(
            // First cycle: 1-2-3-4-1
            Arrays.asList("1", "2"),
            Arrays.asList("2", "3"),
            Arrays.asList("3", "4"),
            Arrays.asList("4", "1"),
            
            // Second cycle: 2-5-6-7-2
            Arrays.asList("2", "5"),
            Arrays.asList("5", "6"),
            Arrays.asList("6", "7"),
            Arrays.asList("7", "2"),
            
            // Connecting the cycles: 3-8-9-7
            Arrays.asList("3", "8"),
            Arrays.asList("8", "9"),
            Arrays.asList("9", "7")
        );

        UndirectedGraph<String> graph = GraphFactory.createGraphFromEdges(edges);

        System.out.println("Graph structure:");
        System.out.println(graph.toString());

        System.out.println("\nPath from 1 to 9: " + graph.findPath("1", "9"));
        System.out.println("Has cycle? " + graph.hasCycle());
        System.out.println("Is connected? " + graph.isConnected());
        System.out.println();
    }

    /**
     * Example 3: Network-like graph
     */
    public static void example3_NetworkLikeGraph() {
        System.out.println("=== Network-like Graph ===");

        List<List<String>> edges = Arrays.asList(
            // Core network
            Arrays.asList("Router1", "Router2"),
            Arrays.asList("Router2", "Router3"),
            Arrays.asList("Router3", "Router4"),
            Arrays.asList("Router4", "Router1"), // Creates a cycle in the core
            
            // Access layer
            Arrays.asList("Router1", "Switch1"),
            Arrays.asList("Router2", "Switch2"),
            Arrays.asList("Router3", "Switch3"),
            Arrays.asList("Router4", "Switch4"),
            
            // End devices
            Arrays.asList("Switch1", "PC1"),
            Arrays.asList("Switch1", "PC2"),
            Arrays.asList("Switch2", "PC3"),
            Arrays.asList("Switch3", "PC4"),
            Arrays.asList("Switch4", "PC5")
        );

        UndirectedGraph<String> graph = GraphFactory.createGraphFromEdges(edges);

        System.out.println("Network topology:");
        System.out.println(graph.toString());

        System.out.println("\nPath from PC1 to PC5: " + graph.findPath("PC1", "PC5"));
        System.out.println("Has cycle? " + graph.hasCycle());
        System.out.println("Is connected? " + graph.isConnected());
        System.out.println();
    }

    /**
     * Example 4: Demonstrating that order doesn't matter
     */
    public static void example4_OrderIndependence() {
        System.out.println("=== Order Independence ===");

        List<List<String>> edges1 = Arrays.asList(
            Arrays.asList("X", "Y"),
            Arrays.asList("Y", "Z"),
            Arrays.asList("Z", "X")
        );

        List<List<String>> edges2 = Arrays.asList(
            Arrays.asList("Y", "X"), // Same edge, different order
            Arrays.asList("Z", "Y"), // Same edge, different order
            Arrays.asList("X", "Z")  // Same edge, different order
        );

        UndirectedGraph<String> graph1 = GraphFactory.createGraphFromEdges(edges1);
        UndirectedGraph<String> graph2 = GraphFactory.createGraphFromEdges(edges2);

        System.out.println("Graph A structure:");
        System.out.println(graph1.toString());

        System.out.println("\nGraph B structure:");
        System.out.println(graph2.toString());

        System.out.println("\nBoth graphs have cycles? " + 
            (graph1.hasCycle() == graph2.hasCycle()));
        System.out.println("Both graphs connected? " + 
            (graph1.isConnected() == graph2.isConnected()));
        System.out.println();
    }

    /**
     * Example 5: Graph statistics
     */
    public static void example5_GraphStatistics() {
        System.out.println("=== Graph Statistics ===");

        List<List<String>> edges = Arrays.asList(
            Arrays.asList("A", "B"),
            Arrays.asList("B", "C"),
            Arrays.asList("C", "D"),
            Arrays.asList("D", "A"),
            Arrays.asList("B", "E"),
            Arrays.asList("E", "F"),
            Arrays.asList("F", "G"),
            Arrays.asList("G", "B") // Creates another cycle
        );

        UndirectedGraph<String> graph = GraphFactory.createGraphFromEdges(edges);

        System.out.println("Graph structure:");
        System.out.println(graph.toString());

        UndirectedGraph.GraphStats stats = graph.getStats();
        System.out.println("\nGraph statistics:");
        System.out.println("Nodes: " + stats.nodeCount);
        System.out.println("Edges: " + stats.edgeCount);
        System.out.println("Connected: " + stats.isConnected);
        System.out.println("Has cycles: " + stats.hasCycle);
        System.out.println("Connected components: " + stats.connectedComponents);
        System.out.println();
    }

    /**
     * Example 6: Path finding demonstration
     */
    public static void example6_PathFindingDemonstration() {
        System.out.println("=== Path Finding Demonstration ===");

        List<List<String>> edges = Arrays.asList(
            Arrays.asList("Start", "A"),
            Arrays.asList("A", "B"),
            Arrays.asList("B", "C"),
            Arrays.asList("C", "End"),
            Arrays.asList("A", "D"),
            Arrays.asList("D", "E"),
            Arrays.asList("E", "End"), // Alternative path
            Arrays.asList("B", "F"),
            Arrays.asList("F", "G"),
            Arrays.asList("G", "End")  // Third path
        );

        UndirectedGraph<String> graph = GraphFactory.createGraphFromEdges(edges);

        System.out.println("Graph structure:");
        System.out.println(graph.toString());

        System.out.println("\nPath from Start to End: " + graph.findPath("Start", "End"));
        System.out.println();
    }

    /**
     * Example 7: Disconnected graph
     */
    public static void example7_DisconnectedGraph() {
        System.out.println("=== Disconnected Graph ===");

        List<List<String>> edges = Arrays.asList(
            // Component 1: A-B-C
            Arrays.asList("A", "B"),
            Arrays.asList("B", "C"),
            
            // Component 2: D-E-F
            Arrays.asList("D", "E"),
            Arrays.asList("E", "F"),
            
            // Component 3: G-H (with cycle)
            Arrays.asList("G", "H"),
            Arrays.asList("H", "I"),
            Arrays.asList("I", "G")
        );

        UndirectedGraph<String> graph = GraphFactory.createGraphFromEdges(edges);

        System.out.println("Graph structure:");
        System.out.println(graph.toString());

        System.out.println("\nIs connected? " + graph.isConnected());
        System.out.println("Has cycles? " + graph.hasCycle());
        System.out.println("Connected components:");
        List<List<String>> components = graph.getConnectedComponents();
        for (int i = 0; i < components.size(); i++) {
            System.out.println("  Component " + (i + 1) + ": " + components.get(i));
        }

        System.out.println("\nPath from A to D: " + graph.findPath("A", "D")); // Should be null
        System.out.println();
    }
}


