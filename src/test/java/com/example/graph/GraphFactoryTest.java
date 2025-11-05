package com.example.graph;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

import java.util.*;

/**
 * Test suite for GraphFactory class
 */
class GraphFactoryTest {

    @Test
    @DisplayName("Should create graph from edge pairs")
    void testCreateGraphFromEdges() {
        List<List<String>> edges = Arrays.asList(
            Arrays.asList("A", "B"),
            Arrays.asList("B", "C"),
            Arrays.asList("C", "A")
        );

        UndirectedGraph<String> graph = GraphFactory.createGraphFromEdges(edges);

        assertTrue(graph.hasEdge("A", "B"));
        assertTrue(graph.hasEdge("B", "C"));
        assertTrue(graph.hasEdge("C", "A"));
        assertTrue(graph.hasCycle());
        assertTrue(graph.isConnected());
        assertEquals(3, graph.getStats().nodeCount);
        assertEquals(3, graph.getStats().edgeCount);
    }

    @Test
    @DisplayName("Should create graph from varargs edge pairs")
    void testCreateGraphFromEdgesVarargs() {
        @SuppressWarnings("unchecked")
        List<String>[] edges = new List[]{
            Arrays.asList("X", "Y"),
            Arrays.asList("Y", "Z"),
            Arrays.asList("Z", "X")
        };

        UndirectedGraph<String> graph = GraphFactory.createGraphFromEdges(edges);

        assertTrue(graph.hasEdge("X", "Y"));
        assertTrue(graph.hasEdge("Y", "Z"));
        assertTrue(graph.hasEdge("Z", "X"));
        assertTrue(graph.hasCycle());
    }

    @Test
    @DisplayName("Should throw exception for invalid edge format")
    void testInvalidEdgeFormat() {
        List<List<String>> invalidEdges = Arrays.asList(
            Arrays.asList("A", "B", "C") // Too many nodes in edge
        );

        assertThrows(IllegalArgumentException.class, 
            () -> GraphFactory.createGraphFromEdges(invalidEdges));
    }

    @Test
    @DisplayName("Should create graph from adjacency list map")
    void testCreateGraphFromAdjacencyListMap() {
        Map<String, List<String>> adjacencyList = new HashMap<>();
        adjacencyList.put("A", Arrays.asList("B", "C"));
        adjacencyList.put("B", Arrays.asList("A", "D"));
        adjacencyList.put("C", Arrays.asList("A"));
        adjacencyList.put("D", Arrays.asList("B"));

        UndirectedGraph<String> graph = GraphFactory.createGraphFromAdjacencyList(adjacencyList);

        assertTrue(graph.hasEdge("A", "B"));
        assertTrue(graph.hasEdge("A", "C"));
        assertTrue(graph.hasEdge("B", "D"));
        assertEquals(4, graph.getStats().nodeCount);
        assertEquals(3, graph.getStats().edgeCount);
    }

    @Test
    @DisplayName("Should create graph from adjacency list nested lists")
    void testCreateGraphFromAdjacencyListNested() {
        List<List<String>> adjacencyList = Arrays.asList(
            Arrays.asList("A", "B", "C"),
            Arrays.asList("B", "A", "D"),
            Arrays.asList("C", "A"),
            Arrays.asList("D", "B")
        );

        UndirectedGraph<String> graph = GraphFactory.createGraphFromAdjacencyList(adjacencyList);

        assertTrue(graph.hasEdge("A", "B"));
        assertTrue(graph.hasEdge("A", "C"));
        assertTrue(graph.hasEdge("B", "D"));
        assertEquals(4, graph.getStats().nodeCount);
        assertEquals(3, graph.getStats().edgeCount);
    }

    @Test
    @DisplayName("Should create graph from string representation")
    void testCreateGraphFromString() {
        String edgeString = "A-B,B-C,C-D,D-A";
        
        UndirectedGraph<String> graph = GraphFactory.createGraphFromString(edgeString);

        assertTrue(graph.hasEdge("A", "B"));
        assertTrue(graph.hasEdge("B", "C"));
        assertTrue(graph.hasEdge("C", "D"));
        assertTrue(graph.hasEdge("D", "A"));
        assertTrue(graph.hasCycle());
        assertEquals(4, graph.getStats().nodeCount);
        assertEquals(4, graph.getStats().edgeCount);
    }

    @Test
    @DisplayName("Should handle empty string input")
    void testCreateGraphFromEmptyString() {
        UndirectedGraph<String> graph1 = GraphFactory.createGraphFromString("");
        UndirectedGraph<String> graph2 = GraphFactory.createGraphFromString(null);

        assertEquals(0, graph1.getStats().nodeCount);
        assertEquals(0, graph2.getStats().nodeCount);
    }

    @Test
    @DisplayName("Should create complete graph")
    void testCreateCompleteGraph() {
        List<String> nodes = Arrays.asList("A", "B", "C", "D");
        
        UndirectedGraph<String> graph = GraphFactory.createCompleteGraph(nodes);

        // In a complete graph, every node should be connected to every other node
        for (String node1 : nodes) {
            for (String node2 : nodes) {
                if (!node1.equals(node2)) {
                    assertTrue(graph.hasEdge(node1, node2), 
                        "Complete graph should have edge between " + node1 + " and " + node2);
                }
            }
        }

        assertEquals(4, graph.getStats().nodeCount);
        assertEquals(6, graph.getStats().edgeCount); // 4C2 = 6 edges
        assertTrue(graph.isConnected());
        assertTrue(graph.hasCycle());
    }

    @Test
    @DisplayName("Should create path graph")
    void testCreatePathGraph() {
        List<String> nodes = Arrays.asList("A", "B", "C", "D");
        
        UndirectedGraph<String> graph = GraphFactory.createPathGraph(nodes);

        assertTrue(graph.hasEdge("A", "B"));
        assertTrue(graph.hasEdge("B", "C"));
        assertTrue(graph.hasEdge("C", "D"));
        assertFalse(graph.hasEdge("A", "C")); // No direct edge
        assertFalse(graph.hasEdge("A", "D")); // No direct edge

        assertTrue(graph.isConnected());
        assertFalse(graph.hasCycle()); // Path graph has no cycles
        assertEquals(4, graph.getStats().nodeCount);
        assertEquals(3, graph.getStats().edgeCount);
    }

    @Test
    @DisplayName("Should create cycle graph")
    void testCreateCycleGraph() {
        List<String> nodes = Arrays.asList("A", "B", "C", "D");
        
        UndirectedGraph<String> graph = GraphFactory.createCycleGraph(nodes);

        assertTrue(graph.hasEdge("A", "B"));
        assertTrue(graph.hasEdge("B", "C"));
        assertTrue(graph.hasEdge("C", "D"));
        assertTrue(graph.hasEdge("D", "A")); // Cycle completion

        assertTrue(graph.isConnected());
        assertTrue(graph.hasCycle());
        assertEquals(4, graph.getStats().nodeCount);
        assertEquals(4, graph.getStats().edgeCount);
    }

    @Test
    @DisplayName("Should create star graph")
    void testCreateStarGraph() {
        String center = "Center";
        List<String> leaves = Arrays.asList("A", "B", "C", "D");
        
        UndirectedGraph<String> graph = GraphFactory.createStarGraph(center, leaves);

        for (String leaf : leaves) {
            assertTrue(graph.hasEdge(center, leaf));
            assertFalse(graph.hasEdge("A", "B")); // No edges between leaves
        }

        assertTrue(graph.isConnected());
        assertFalse(graph.hasCycle()); // Star graph has no cycles
        assertEquals(5, graph.getStats().nodeCount);
        assertEquals(4, graph.getStats().edgeCount);
    }

    @Test
    @DisplayName("Should handle empty inputs gracefully")
    void testEmptyInputs() {
        // Empty edge list
        UndirectedGraph<String> graph1 = GraphFactory.createGraphFromEdges(new ArrayList<>());
        assertEquals(0, graph1.getStats().nodeCount);

        // Empty adjacency list
        UndirectedGraph<String> graph2 = GraphFactory.createGraphFromAdjacencyList(new HashMap<>());
        assertEquals(0, graph2.getStats().nodeCount);

        // Empty node list for complete graph
        UndirectedGraph<String> graph3 = GraphFactory.createCompleteGraph(new ArrayList<>());
        assertEquals(0, graph3.getStats().nodeCount);

        // Single node path
        UndirectedGraph<String> graph4 = GraphFactory.createPathGraph(Arrays.asList("A"));
        assertEquals(1, graph4.getStats().nodeCount);
        assertEquals(0, graph4.getStats().edgeCount);
    }

    @Test
    @DisplayName("Should work with different node types")
    void testDifferentNodeTypes() {
        // Test with Integer nodes
        List<List<Integer>> intEdges = Arrays.asList(
            Arrays.asList(1, 2),
            Arrays.asList(2, 3),
            Arrays.asList(3, 1)
        );
        
        UndirectedGraph<Integer> intGraph = GraphFactory.createGraphFromEdges(intEdges);
        assertTrue(intGraph.hasEdge(1, 2));
        assertTrue(intGraph.hasCycle());
        assertEquals(3, intGraph.getStats().nodeCount);

        // Test with custom objects (if they implement equals/hashCode)
        List<List<String>> stringEdges = Arrays.asList(
            Arrays.asList("Node1", "Node2"),
            Arrays.asList("Node2", "Node3")
        );
        
        UndirectedGraph<String> stringGraph = GraphFactory.createGraphFromEdges(stringEdges);
        assertTrue(stringGraph.hasEdge("Node1", "Node2"));
        assertEquals(3, stringGraph.getStats().nodeCount);
    }
}


