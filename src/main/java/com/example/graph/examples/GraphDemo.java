package com.example.graph.examples;

import com.example.graph.GraphFactory;
import com.example.graph.UndirectedGraph;

import java.util.*;

/**
 * Comprehensive Demo: Advanced Undirected Graph Operations
 * 
 * This demonstrates advanced usage scenarios and complex graph operations
 * including performance testing, various graph types, and real-world applications.
 */
public class GraphDemo {

    public static void main(String[] args) {
        System.out.println("🎯 Advanced Undirected Graph Data Structure Demo");
        System.out.println("===============================================\n");

        demo1_SocialNetworkAnalysis();
        demo2_ComputerNetworkTopology();
        demo3_MazeGenerationAndSolving();
        demo4_DependencyGraphModeling();
        demo5_PerformanceBenchmarks();
        demo6_GraphVisualization();
        demo7_RealWorldApplications();
    }

    /**
     * Demo 1: Social Network Analysis
     */
    public static void demo1_SocialNetworkAnalysis() {
        System.out.println("=== Social Network Analysis ===");

        // Create a social network
        List<List<String>> socialEdges = Arrays.asList(
            Arrays.asList("Alice", "Bob"),
            Arrays.asList("Alice", "Charlie"),
            Arrays.asList("Alice", "Diana"),
            Arrays.asList("Bob", "Eve"),
            Arrays.asList("Bob", "Frank"),
            Arrays.asList("Charlie", "Grace"),
            Arrays.asList("Charlie", "Henry"),
            Arrays.asList("Diana", "Ivy"),
            Arrays.asList("Eve", "Jack"),
            Arrays.asList("Grace", "Ivy"),
            Arrays.asList("Henry", "Jack"),
            Arrays.asList("Frank", "Grace") // Creates connections between clusters
        );

        UndirectedGraph<String> socialGraph = GraphFactory.createGraphFromEdges(socialEdges);

        System.out.println("Social Network Structure:");
        System.out.println(socialGraph.toString());

        // Analyze the network
        UndirectedGraph.GraphStats stats = socialGraph.getStats();
        System.out.println("\nNetwork Analysis:");
        System.out.println("Total people: " + stats.nodeCount);
        System.out.println("Total connections: " + stats.edgeCount);
        System.out.println("Is everyone connected? " + stats.isConnected);
        System.out.println("Has social circles (cycles)? " + stats.hasCycle);

        // Find shortest path between two people
        List<String> path = socialGraph.findPath("Alice", "Jack");
        System.out.println("\nPath from Alice to Jack: " + path);
        if (path != null) {
            System.out.println("Degrees of separation: " + (path.size() - 1));
        }

        // Analyze connected components (social groups)
        List<List<String>> components = socialGraph.getConnectedComponents();
        System.out.println("\nSocial Groups (Connected Components):");
        for (int i = 0; i < components.size(); i++) {
            System.out.println("Group " + (i + 1) + ": " + components.get(i));
        }
        System.out.println();
    }

    /**
     * Demo 2: Computer Network Topology
     */
    public static void demo2_ComputerNetworkTopology() {
        System.out.println("=== Computer Network Topology ===");

        // Create a network topology with redundancy
        List<List<String>> networkEdges = Arrays.asList(
            // Core backbone (with redundancy)
            Arrays.asList("Core1", "Core2"),
            Arrays.asList("Core2", "Core3"),
            Arrays.asList("Core3", "Core4"),
            Arrays.asList("Core4", "Core1"), // Creates redundant paths
            
            // Distribution layer
            Arrays.asList("Core1", "Dist1"),
            Arrays.asList("Core2", "Dist2"),
            Arrays.asList("Core3", "Dist3"),
            Arrays.asList("Core4", "Dist4"),
            
            // Access layer
            Arrays.asList("Dist1", "Access1"),
            Arrays.asList("Dist1", "Access2"),
            Arrays.asList("Dist2", "Access3"),
            Arrays.asList("Dist3", "Access4"),
            Arrays.asList("Dist4", "Access5"),
            
            // End devices
            Arrays.asList("Access1", "Server1"),
            Arrays.asList("Access1", "Server2"),
            Arrays.asList("Access2", "PC1"),
            Arrays.asList("Access2", "PC2"),
            Arrays.asList("Access3", "PC3"),
            Arrays.asList("Access4", "PC4"),
            Arrays.asList("Access5", "PC5")
        );

        UndirectedGraph<String> network = GraphFactory.createGraphFromEdges(networkEdges);

        System.out.println("Network Topology:");
        System.out.println(network.toString());

        // Analyze network resilience
        UndirectedGraph.GraphStats networkStats = network.getStats();
        System.out.println("\nNetwork Analysis:");
        System.out.println("Total devices: " + networkStats.nodeCount);
        System.out.println("Total connections: " + networkStats.edgeCount);
        System.out.println("Network is fully connected: " + networkStats.isConnected);
        System.out.println("Has redundant paths (cycles): " + networkStats.hasCycle);

        // Test connectivity between different network segments
        System.out.println("\nConnectivity Tests:");
        System.out.println("Server1 to PC5: " + network.findPath("Server1", "PC5"));
        System.out.println("Core1 to Core3: " + network.findPath("Core1", "Core3"));

        // Analyze network segments
        List<List<String>> segments = network.getConnectedComponents();
        System.out.println("\nNetwork Segments: " + segments.size());
        System.out.println();
    }

    /**
     * Demo 3: Maze Generation and Solving
     */
    public static void demo3_MazeGenerationAndSolving() {
        System.out.println("=== Maze Generation and Solving ===");

        // Create a maze-like structure (grid graph with some walls removed)
        List<List<String>> mazeEdges = Arrays.asList(
            // Row 1
            Arrays.asList("1,1", "1,2"),
            Arrays.asList("1,2", "1,3"),
            // Arrays.asList("1,3", "1,4"), // Wall - no connection
            
            // Row 2
            Arrays.asList("2,1", "2,2"),
            // Arrays.asList("2,2", "2,3"), // Wall - no connection
            Arrays.asList("2,3", "2,4"),
            
            // Row 3
            // Arrays.asList("3,1", "3,2"), // Wall - no connection
            Arrays.asList("3,2", "3,3"),
            Arrays.asList("3,3", "3,4"),
            
            // Row 4
            Arrays.asList("4,1", "4,2"),
            Arrays.asList("4,2", "4,3"),
            Arrays.asList("4,3", "4,4"),
            
            // Vertical connections
            Arrays.asList("1,1", "2,1"),
            Arrays.asList("2,1", "3,1"),
            Arrays.asList("3,1", "4,1"),
            
            Arrays.asList("1,2", "2,2"),
            Arrays.asList("2,2", "3,2"),
            Arrays.asList("3,2", "4,2"),
            
            // Arrays.asList("1,3", "2,3"), // Wall - no connection
            Arrays.asList("2,3", "3,3"),
            Arrays.asList("3,3", "4,3"),
            
            Arrays.asList("1,4", "2,4"),
            Arrays.asList("2,4", "3,4"),
            Arrays.asList("3,4", "4,4")
        );

        UndirectedGraph<String> maze = GraphFactory.createGraphFromEdges(mazeEdges);

        System.out.println("Maze Structure (4x4 grid with walls):");
        System.out.println(maze.toString());

        // Solve the maze
        List<String> solution = maze.findPath("1,1", "4,4");
        System.out.println("\nMaze Solution (from 1,1 to 4,4):");
        if (solution != null) {
            System.out.println("Path: " + solution);
            System.out.println("Steps required: " + (solution.size() - 1));
        } else {
            System.out.println("No solution found!");
        }

        // Analyze maze structure
        UndirectedGraph.GraphStats mazeStats = maze.getStats();
        System.out.println("\nMaze Analysis:");
        System.out.println("Total cells: " + mazeStats.nodeCount);
        System.out.println("Total passages: " + mazeStats.edgeCount);
        System.out.println("Is maze solvable? " + (solution != null));
        System.out.println();
    }

    /**
     * Demo 4: Dependency Graph Modeling
     */
    public static void demo4_DependencyGraphModeling() {
        System.out.println("=== Dependency Graph Modeling ===");

        // Create a software dependency graph
        List<List<String>> dependencyEdges = Arrays.asList(
            // Core dependencies
            Arrays.asList("Database", "Backend"),
            Arrays.asList("Backend", "API"),
            Arrays.asList("API", "Frontend"),
            
            // Authentication dependencies
            Arrays.asList("AuthService", "Backend"),
            Arrays.asList("AuthService", "API"),
            
            // Cache dependencies
            Arrays.asList("Redis", "Backend"),
            Arrays.asList("Redis", "API"),
            
            // Frontend dependencies
            Arrays.asList("UI", "Frontend"),
            Arrays.asList("CSS", "UI"),
            Arrays.asList("JavaScript", "UI"),
            
            // Monitoring dependencies
            Arrays.asList("Logging", "Backend"),
            Arrays.asList("Logging", "API"),
            Arrays.asList("Metrics", "Backend"),
            Arrays.asList("Metrics", "Frontend")
        );

        UndirectedGraph<String> dependencyGraph = GraphFactory.createGraphFromEdges(dependencyEdges);

        System.out.println("Dependency Graph Structure:");
        System.out.println(dependencyGraph.toString());

        // Analyze dependencies
        UndirectedGraph.GraphStats depStats = dependencyGraph.getStats();
        System.out.println("\nDependency Analysis:");
        System.out.println("Total components: " + depStats.nodeCount);
        System.out.println("Total dependencies: " + depStats.edgeCount);
        System.out.println("System is connected: " + depStats.isConnected);
        System.out.println("Has circular dependencies: " + depStats.hasCycle);

        // Find critical paths
        System.out.println("\nCritical Paths:");
        System.out.println("Database to Frontend: " + dependencyGraph.findPath("Database", "Frontend"));
        System.out.println("AuthService to UI: " + dependencyGraph.findPath("AuthService", "UI"));

        // Analyze component clusters
        List<List<String>> clusters = dependencyGraph.getConnectedComponents();
        System.out.println("\nComponent Clusters: " + clusters.size());
        System.out.println();
    }

    /**
     * Demo 5: Performance Benchmarks
     */
    public static void demo5_PerformanceBenchmarks() {
        System.out.println("=== Performance Benchmarks ===");

        // Test with different graph sizes
        int[] sizes = {100, 500, 1000, 2000};
        
        for (int size : sizes) {
            System.out.println("\nTesting with " + size + " nodes:");
            
            // Create a large cycle graph
            long startTime = System.nanoTime();
            List<String> nodes = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                nodes.add("Node" + i);
            }
            
            UndirectedGraph<String> largeGraph = GraphFactory.createCycleGraph(nodes);
            long creationTime = System.nanoTime() - startTime;
            
            // Test path finding performance
            startTime = System.nanoTime();
            List<String> path = largeGraph.findPath("Node0", "Node" + (size / 2));
            long pathFindingTime = System.nanoTime() - startTime;
            
            // Test cycle detection performance
            startTime = System.nanoTime();
            boolean hasCycle = largeGraph.hasCycle();
            long cycleDetectionTime = System.nanoTime() - startTime;
            
            // Test connectivity performance
            startTime = System.nanoTime();
            boolean isConnected = largeGraph.isConnected();
            long connectivityTime = System.nanoTime() - startTime;
            
            System.out.println("  Creation time: " + (creationTime / 1_000_000) + " ms");
            System.out.println("  Path finding time: " + (pathFindingTime / 1_000_000) + " ms");
            System.out.println("  Cycle detection time: " + (cycleDetectionTime / 1_000_000) + " ms");
            System.out.println("  Connectivity check time: " + (connectivityTime / 1_000_000) + " ms");
            System.out.println("  Path length: " + (path != null ? path.size() : 0));
            System.out.println("  Has cycle: " + hasCycle);
            System.out.println("  Is connected: " + isConnected);
        }
        System.out.println();
    }

    /**
     * Demo 6: Graph Visualization (Text-based)
     */
    public static void demo6_GraphVisualization() {
        System.out.println("=== Graph Visualization (Text-based) ===");

        // Create a simple graph for visualization
        List<List<String>> edges = Arrays.asList(
            Arrays.asList("A", "B"),
            Arrays.asList("B", "C"),
            Arrays.asList("C", "D"),
            Arrays.asList("D", "A"),
            Arrays.asList("B", "E"),
            Arrays.asList("E", "F")
        );

        UndirectedGraph<String> graph = GraphFactory.createGraphFromEdges(edges);

        System.out.println("Graph Structure:");
        System.out.println(graph.toString());

        // Create adjacency matrix visualization
        System.out.println("\nAdjacency Matrix:");
        Set<String> nodes = graph.getNodes();
        List<String> nodeList = new ArrayList<>(nodes);
        Collections.sort(nodeList); // Sort for consistent output
        
        // Header
        System.out.print("   ");
        for (String node : nodeList) {
            System.out.printf("%4s", node);
        }
        System.out.println();
        
        // Matrix rows
        for (String node1 : nodeList) {
            System.out.printf("%3s", node1);
            for (String node2 : nodeList) {
                System.out.printf("%4s", graph.hasEdge(node1, node2) ? "1" : "0");
            }
            System.out.println();
        }

        // Node degree visualization
        System.out.println("\nNode Degrees:");
        for (String node : nodeList) {
            System.out.println(node + ": " + graph.getDegree(node) + " connections");
        }
        System.out.println();
    }

    /**
     * Demo 7: Real-world Applications
     */
    public static void demo7_RealWorldApplications() {
        System.out.println("=== Real-world Applications ===");

        // Application 1: Transportation Network
        System.out.println("1. Transportation Network:");
        List<List<String>> transportEdges = Arrays.asList(
            Arrays.asList("CityA", "CityB"),
            Arrays.asList("CityB", "CityC"),
            Arrays.asList("CityC", "CityD"),
            Arrays.asList("CityD", "CityA"),
            Arrays.asList("CityB", "CityE"),
            Arrays.asList("CityE", "CityF"),
            Arrays.asList("CityF", "CityC")
        );

        UndirectedGraph<String> transportNetwork = GraphFactory.createGraphFromEdges(transportEdges);
        List<String> route = transportNetwork.findPath("CityA", "CityF");
        System.out.println("Route from CityA to CityF: " + route);
        System.out.println("Network has cycles (alternative routes): " + transportNetwork.hasCycle());

        // Application 2: Game Map
        System.out.println("\n2. Game Map:");
        List<List<String>> gameEdges = Arrays.asList(
            Arrays.asList("Start", "Room1"),
            Arrays.asList("Room1", "Room2"),
            Arrays.asList("Room2", "Room3"),
            Arrays.asList("Room3", "Room4"),
            Arrays.asList("Room4", "Boss"),
            Arrays.asList("Room1", "SecretRoom"),
            Arrays.asList("SecretRoom", "Room3") // Secret passage
        );

        UndirectedGraph<String> gameMap = GraphFactory.createGraphFromEdges(gameEdges);
        List<String> gamePath = gameMap.findPath("Start", "Boss");
        System.out.println("Path to boss: " + gamePath);
        System.out.println("Map has secret passages: " + gameMap.hasCycle());

        // Application 3: Family Tree (simplified)
        System.out.println("\n3. Family Connections:");
        List<List<String>> familyEdges = Arrays.asList(
            Arrays.asList("Grandpa", "Father"),
            Arrays.asList("Grandpa", "Uncle"),
            Arrays.asList("Father", "Son"),
            Arrays.asList("Father", "Daughter"),
            Arrays.asList("Uncle", "Cousin"),
            Arrays.asList("Grandma", "Father"),
            Arrays.asList("Grandma", "Uncle")
        );

        UndirectedGraph<String> familyTree = GraphFactory.createGraphFromEdges(familyEdges);
        List<String> familyPath = familyTree.findPath("Grandpa", "Cousin");
        System.out.println("Family connection path: " + familyPath);
        System.out.println("Family is connected: " + familyTree.isConnected());

        System.out.println("\n=== Demo Complete ===");
    }
}


