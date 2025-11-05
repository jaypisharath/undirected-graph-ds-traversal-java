package com.example.graph;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

/**
 * Test suite for UndirectedGraph data structure
 * 
 * Demonstrates various graph operations including:
 * - Graph construction from edge pairs
 * - Path finding
 * - Cycle detection
 * - Connected components
 * - Graph traversal
 */
class UndirectedGraphTest {
    private UndirectedGraph<String> graph;

    @BeforeEach
    void setUp() {
        graph = new UndirectedGraph<>();
    }

    @Test
    @DisplayName("Should add nodes and edges")
    void testAddNodesAndEdges() {
        graph.addNode("A");
        graph.addNode("B");
        graph.addEdge("A", "B");

        assertEquals(Set.of("A", "B"), graph.getNodes());
        assertTrue(graph.hasEdge("A", "B"));
        assertTrue(graph.hasEdge("B", "A")); // Undirected
        assertEquals(Set.of("B"), graph.getNeighbors("A"));
        assertEquals(Set.of("A"), graph.getNeighbors("B"));
    }

    @Test
    @DisplayName("Should handle duplicate edges")
    void testDuplicateEdges() {
        graph.addEdge("A", "B");
        graph.addEdge("A", "B"); // Duplicate
        graph.addEdge("B", "A"); // Reverse duplicate

        assertEquals(Set.of("B"), graph.getNeighbors("A"));
        assertEquals(Set.of("A"), graph.getNeighbors("B"));
    }

    @Test
    @DisplayName("Should remove edges and nodes")
    void testRemoveEdgesAndNodes() {
        graph.addEdge("A", "B");
        graph.addEdge("B", "C");
        
        graph.removeEdge("A", "B");
        assertFalse(graph.hasEdge("A", "B"));
        assertFalse(graph.hasEdge("B", "A"));
        assertEquals(Set.of(), graph.getNeighbors("A"));

        graph.removeNode("B");
        assertFalse(graph.getNodes().contains("B"));
        assertFalse(graph.hasEdge("B", "C"));
        assertEquals(Set.of(), graph.getNeighbors("C"));
    }

    @Test
    @DisplayName("Should get correct node degrees")
    void testNodeDegrees() {
        graph.addEdge("A", "B");
        graph.addEdge("B", "C");
        graph.addEdge("C", "A");

        assertEquals(2, graph.getDegree("A"));
        assertEquals(2, graph.getDegree("B"));
        assertEquals(2, graph.getDegree("C"));
        assertEquals(0, graph.getDegree("D")); // Non-existent node
    }

    @Test
    @DisplayName("Should detect connected graph")
    void testConnectedGraph() {
        // Connected graph
        graph.addEdge("A", "B");
        graph.addEdge("B", "C");
        graph.addEdge("C", "A");
        assertTrue(graph.isConnected());

        // Disconnected graph
        graph.addNode("D");
        graph.addNode("E");
        graph.addEdge("D", "E");
        assertFalse(graph.isConnected());
    }

    @Test
    @DisplayName("Should find paths between nodes")
    void testFindPath() {
        graph.addEdge("A", "B");
        graph.addEdge("B", "C");
        graph.addEdge("C", "D");
        graph.addEdge("D", "A");
        graph.addEdge("B", "E");

        List<String> path = graph.findPath("A", "E");
        assertNotNull(path);
        assertEquals("A", path.get(0));
        assertEquals("E", path.get(path.size() - 1));
        
        // Path should be valid (each consecutive pair should be connected)
        for (int i = 0; i < path.size() - 1; i++) {
            assertTrue(graph.hasEdge(path.get(i), path.get(i + 1)));
        }
    }

    @Test
    @DisplayName("Should return null for non-existent paths")
    void testNonExistentPath() {
        graph.addEdge("A", "B");
        graph.addEdge("C", "D");

        assertNull(graph.findPath("A", "C"));
        assertNull(graph.findPath("A", "E")); // Non-existent node
    }

    @Test
    @DisplayName("Should detect cycles")
    void testCycleDetection() {
        // Graph with cycle
        graph.addEdge("A", "B");
        graph.addEdge("B", "C");
        graph.addEdge("C", "A");
        assertTrue(graph.hasCycle());

        // Graph without cycle (tree)
        graph = new UndirectedGraph<>();
        graph.addEdge("A", "B");
        graph.addEdge("B", "C");
        graph.addEdge("B", "D");
        assertFalse(graph.hasCycle());
    }

    @Test
    @DisplayName("Should handle empty graph")
    void testEmptyGraph() {
        assertTrue(graph.isConnected());
        assertFalse(graph.hasCycle());
        assertEquals(0, graph.getNodes().size());
        assertEquals(0, graph.getConnectedComponents().size());
    }

    @Test
    @DisplayName("Should get connected components")
    void testConnectedComponents() {
        // Component 1: A-B-C
        graph.addEdge("A", "B");
        graph.addEdge("B", "C");
        
        // Component 2: D-E-F
        graph.addEdge("D", "E");
        graph.addEdge("E", "F");
        
        // Component 3: G (single node)
        graph.addNode("G");

        List<List<String>> components = graph.getConnectedComponents();
        assertEquals(3, components.size());

        // Sort components by size for consistent testing
        components.sort(Comparator.comparingInt(List::size));

        assertEquals(List.of("G"), components.get(0));
        assertEquals(3, components.get(1).size());
        assertEquals(3, components.get(2).size());
    }

    @Test
    @DisplayName("Should provide correct graph statistics")
    void testGraphStats() {
        graph.addEdge("A", "B");
        graph.addEdge("B", "C");
        graph.addEdge("C", "A");
        graph.addEdge("B", "D");

        UndirectedGraph.GraphStats stats = graph.getStats();
        assertEquals(4, stats.nodeCount);
        assertEquals(4, stats.edgeCount);
        assertTrue(stats.isConnected);
        assertTrue(stats.hasCycle);
        assertEquals(1, stats.connectedComponents);
    }

    @Test
    @DisplayName("Should handle complex graph operations")
    void testComplexOperations() {
        // Create a complex graph
        List<List<String>> edges = Arrays.asList(
            Arrays.asList("A", "B"),
            Arrays.asList("B", "C"),
            Arrays.asList("C", "D"),
            Arrays.asList("D", "A"),
            Arrays.asList("B", "E"),
            Arrays.asList("E", "F"),
            Arrays.asList("F", "G"),
            Arrays.asList("G", "B")
        );

        graph = GraphFactory.createGraphFromEdges(edges);

        // Test various operations
        assertTrue(graph.isConnected());
        assertTrue(graph.hasCycle());
        
        List<String> path = graph.findPath("A", "G");
        assertNotNull(path);
        assertEquals("A", path.get(0));
        assertEquals("G", path.get(path.size() - 1));

        UndirectedGraph.GraphStats stats = graph.getStats();
        assertEquals(7, stats.nodeCount);
        assertEquals(8, stats.edgeCount);
        assertTrue(stats.isConnected);
        assertTrue(stats.hasCycle);
        assertEquals(1, stats.connectedComponents);
    }

    @Test
    @DisplayName("Should handle large graphs efficiently")
    void testLargeGraph() {
        // Create a large graph (100 nodes in a cycle)
        List<String> nodes = new ArrayList<>();
        for (int i = 0; i < 100; i++) {
            nodes.add("Node" + i);
        }

        graph = GraphFactory.createCycleGraph(nodes);

        assertTrue(graph.isConnected());
        assertTrue(graph.hasCycle());
        assertEquals(100, graph.getStats().nodeCount);
        assertEquals(100, graph.getStats().edgeCount);

        // Test path finding in large graph
        List<String> path = graph.findPath("Node0", "Node50");
        assertNotNull(path);
        assertTrue(path.size() <= 51); // Should be efficient
    }

    @Test
    @DisplayName("Should handle edge cases")
    void testEdgeCases() {
        // Single node
        graph.addNode("A");
        assertTrue(graph.isConnected());
        assertFalse(graph.hasCycle());
        assertEquals(0, graph.getDegree("A"));

        // Two nodes, no edge
        graph.addNode("B");
        assertFalse(graph.isConnected());
        assertEquals(2, graph.getConnectedComponents().size());

        // Self-loop (if we allow it)
        graph.addEdge("A", "A");
        assertTrue(graph.hasEdge("A", "A"));
        assertEquals(1, graph.getDegree("A"));
        assertTrue(graph.hasCycle());
    }
}


