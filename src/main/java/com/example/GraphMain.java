package com.example;

import com.example.graph.examples.GraphDemo;
import com.example.graph.examples.GraphExamples;

/**
 * Main entry point for the Undirected Graph Data Structure & Traversal
 * 
 * This class provides the main entry point and demonstrates the core functionality
 * of the undirected graph library.
 */
public class GraphMain {

    public static void main(String[] args) {
        System.out.println("🎯 Undirected Graph Data Structure & Traversal");
        System.out.println("=============================================");
        System.out.println("Java implementation of comprehensive graph operations");
        System.out.println("including path finding, cycle detection, and traversal algorithms.\n");

        // Check command line arguments
        if (args.length > 0) {
            switch (args[0].toLowerCase()) {
                case "examples":
                    System.out.println("Running Basic Examples...\n");
                    GraphExamples.main(new String[]{});
                    break;
                case "demo":
                    System.out.println("Running Advanced Demo...\n");
                    GraphDemo.main(new String[]{});
                    break;
                case "both":
                    System.out.println("Running Basic Examples...\n");
                    GraphExamples.main(new String[]{});
                    System.out.println("\n" + generateSeparator(50) + "\n");
                    System.out.println("Running Advanced Demo...\n");
                    GraphDemo.main(new String[]{});
                    break;
                default:
                    printUsage();
            }
        } else {
            // Default: run a quick demonstration
            runQuickDemo();
        }
    }

    /**
     * Run a quick demonstration of the core functionality
     */
    private static void runQuickDemo() {
        System.out.println("Quick Demo - Core Graph Operations");
        System.out.println("=================================\n");

        // Import required classes
        com.example.graph.UndirectedGraph<String> graph;

        // Create a simple graph with cycles
        java.util.List<java.util.List<String>> edges = java.util.Arrays.asList(
            java.util.Arrays.asList("A", "B"),
            java.util.Arrays.asList("B", "C"),
            java.util.Arrays.asList("C", "D"),
            java.util.Arrays.asList("D", "A"), // Creates a cycle
            java.util.Arrays.asList("B", "E")
        );

        graph = com.example.graph.GraphFactory.createGraphFromEdges(edges);

        System.out.println("Graph structure:");
        System.out.println(graph.toString());

        System.out.println("\nPath from A to E: " + graph.findPath("A", "E"));
        System.out.println("Has cycle? " + graph.hasCycle());
        System.out.println("Is connected? " + graph.isConnected());
        
        com.example.graph.UndirectedGraph.GraphStats stats = graph.getStats();
        System.out.println("\nGraph statistics:");
        System.out.println("Nodes: " + stats.nodeCount + ", Edges: " + stats.edgeCount);
        System.out.println("Connected: " + stats.isConnected + ", Has cycles: " + stats.hasCycle);

        System.out.println("\n" + generateSeparator(50));
        System.out.println("Use 'java -cp target/classes com.example.GraphMain examples' for basic examples");
        System.out.println("Use 'java -cp target/classes com.example.GraphMain demo' for advanced demo");
        System.out.println("Use 'java -cp target/classes com.example.GraphMain both' for all demonstrations");
    }

    /**
     * Generate a separator string of specified length
     */
    private static String generateSeparator(int length) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append("=");
        }
        return sb.toString();
    }

    /**
     * Print usage information
     */
    private static void printUsage() {
        System.out.println("Usage: java com.example.GraphMain [option]");
        System.out.println();
        System.out.println("Options:");
        System.out.println("  examples  - Run basic examples demonstrating core functionality");
        System.out.println("  demo      - Run advanced demo with complex scenarios");
        System.out.println("  both      - Run both examples and demo");
        System.out.println("  (no args) - Run quick demonstration (default)");
        System.out.println();
        System.out.println("Examples:");
        System.out.println("  java -cp target/classes com.example.GraphMain examples");
        System.out.println("  java -cp target/classes com.example.GraphMain demo");
        System.out.println("  java -cp target/classes com.example.GraphMain both");
    }
}
