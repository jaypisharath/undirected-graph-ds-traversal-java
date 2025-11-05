# Undirected Graph Data Structure & Traversal (Java)

A comprehensive Java implementation of an undirected graph data structure with advanced traversal algorithms, cycle detection, and path finding capabilities.

## 🚀 Features

- ✅ **Undirected Graph**: Edges have no direction (A-B is the same as B-A)
- ✅ **Connected Graph Support**: Can represent connected and disconnected graphs
- ✅ **Cycle Detection**: Identifies cycles in the graph using DFS
- ✅ **Path Finding**: Finds paths between any two nodes using DFS
- ✅ **Multiple Input Formats**: Supports various ways to construct graphs
- ✅ **Graph Analysis**: Provides comprehensive statistics and connectivity information
- ✅ **Java Support**: Fully implemented with generics for any node type
- ✅ **Comprehensive Testing**: Full test suite with edge cases and performance tests
- ✅ **Maven Build**: Standard Maven project with JUnit testing and code coverage

## 📦 Installation

### Prerequisites
- Java 11 or higher
- Maven 3.6 or higher

### Build and Install

```bash
# Clone or download the project
cd undirected_graph_ds_traversal_java

# Compile the project
mvn compile

# Run tests
mvn test

# Generate test coverage report
mvn jacoco:report

# Package the project
mvn package
```

## 🎯 Quick Start

### Basic Usage

```java
import com.example.graph.GraphFactory;
import com.example.graph.UndirectedGraph;
import java.util.*;

// Create graph from edge pairs
List<List<String>> edges = Arrays.asList(
    Arrays.asList("A", "B"),
    Arrays.asList("B", "C"),
    Arrays.asList("C", "D"),
    Arrays.asList("D", "A"), // Creates a cycle
    Arrays.asList("B", "E")
);

UndirectedGraph<String> graph = GraphFactory.createGraphFromEdges(edges);

// Find path between nodes
List<String> path = graph.findPath("A", "E");
System.out.println(path); // [A, B, E]

// Check for cycles
System.out.println(graph.hasCycle()); // true

// Get graph statistics
UndirectedGraph.GraphStats stats = graph.getStats();
System.out.println(stats);
```

### Running Examples

```bash
# Run the simple examples
java -cp target/classes com.example.GraphMain examples

# Run the comprehensive demo
java -cp target/classes com.example.GraphMain demo

# Run both examples and demo
java -cp target/classes com.example.GraphMain both

# Run quick demonstration (default)
java -cp target/classes com.example.GraphMain
```

## 📚 API Reference

### Core Operations

| Method | Description | Time Complexity |
|--------|-------------|-----------------|
| `addNode(node)` | Add a node to the graph | O(1) |
| `addEdge(node1, node2)` | Add an edge between two nodes | O(1) |
| `removeEdge(node1, node2)` | Remove an edge | O(1) |
| `removeNode(node)` | Remove a node and all its edges | O(degree) |
| `hasEdge(node1, node2)` | Check if edge exists | O(1) |
| `getNeighbors(node)` | Get all neighbors of a node | O(1) |
| `getDegree(node)` | Get the degree of a node | O(1) |

### Graph Analysis

| Method | Description | Time Complexity |
|--------|-------------|-----------------|
| `findPath(start, end)` | Find path between two nodes | O(V + E) |
| `hasCycle()` | Detect if graph contains cycles | O(V + E) |
| `isConnected()` | Check if graph is connected | O(V + E) |
| `getConnectedComponents()` | Get all connected components | O(V + E) |
| `getStats()` | Get comprehensive graph statistics | O(V + E) |

## 🎨 Input Representations

### 1. Array of Edge Pairs (Primary Method)

```java
List<List<String>> edges = Arrays.asList(
    Arrays.asList("A", "B"),
    Arrays.asList("B", "C"),
    Arrays.asList("C", "A") // Creates a triangle (cycle)
);

UndirectedGraph<String> graph = GraphFactory.createGraphFromEdges(edges);
```

### 2. Adjacency List

```java
Map<String, List<String>> adjacencyList = new HashMap<>();
adjacencyList.put("A", Arrays.asList("B", "C"));
adjacencyList.put("B", Arrays.asList("A", "D"));
adjacencyList.put("C", Arrays.asList("A"));
adjacencyList.put("D", Arrays.asList("B"));

UndirectedGraph<String> graph = GraphFactory.createGraphFromAdjacencyList(adjacencyList);
```

### 3. String Representation

```java
String edgeString = "A-B,B-C,C-D,D-A";
UndirectedGraph<String> graph = GraphFactory.createGraphFromString(edgeString);
```

### 4. Special Graph Types

```java
// Complete graph (every node connected to every other)
List<String> nodes = Arrays.asList("A", "B", "C", "D");
UndirectedGraph<String> completeGraph = GraphFactory.createCompleteGraph(nodes);

// Path graph (linear chain)
UndirectedGraph<String> pathGraph = GraphFactory.createPathGraph(nodes);

// Cycle graph (circular chain)
UndirectedGraph<String> cycleGraph = GraphFactory.createCycleGraph(nodes);

// Star graph (one center connected to all leaves)
UndirectedGraph<String> starGraph = GraphFactory.createStarGraph("Center", nodes);
```

## 🔍 Examples

### Example 1: Simple Connected Graph

```java
List<List<String>> edges = Arrays.asList(
    Arrays.asList("A", "B"),
    Arrays.asList("B", "C"),
    Arrays.asList("C", "D"),
    Arrays.asList("D", "A")
);

UndirectedGraph<String> graph = GraphFactory.createGraphFromEdges(edges);

System.out.println(graph.findPath("A", "C")); // [A, B, C] or [A, D, C]
System.out.println(graph.hasCycle()); // true
System.out.println(graph.isConnected()); // true
```

### Example 2: Network Topology

```java
List<List<String>> networkEdges = Arrays.asList(
    Arrays.asList("Router1", "Router2"),
    Arrays.asList("Router2", "Router3"),
    Arrays.asList("Router3", "Router4"),
    Arrays.asList("Router4", "Router1"), // Creates a cycle in the core
    Arrays.asList("Router1", "Switch1"),
    Arrays.asList("Switch1", "PC1")
);

UndirectedGraph<String> network = GraphFactory.createGraphFromEdges(networkEdges);

System.out.println(network.findPath("PC1", "Router3")); 
// [PC1, Switch1, Router1, Router2, Router3]
```

### Example 3: Social Network

```java
List<List<String>> socialEdges = Arrays.asList(
    Arrays.asList("Alice", "Bob"),
    Arrays.asList("Alice", "Charlie"),
    Arrays.asList("Bob", "David"),
    Arrays.asList("Charlie", "Eve"),
    Arrays.asList("David", "Eve"),
    Arrays.asList("Eve", "Frank"),
    Arrays.asList("Frank", "Grace"),
    Arrays.asList("Grace", "Alice") // Creates a cycle
);

UndirectedGraph<String> socialGraph = GraphFactory.createGraphFromEdges(socialEdges);

System.out.println(socialGraph.findPath("Alice", "Frank")); 
// [Alice, Charlie, Eve, Frank]
```

## 🧪 Testing

The project includes comprehensive tests covering:

- Basic operations (add/remove nodes and edges)
- Path finding algorithms
- Cycle detection
- Connected components
- Edge cases and error handling
- Performance with large graphs

```bash
# Run all tests
mvn test

# Run tests with coverage
mvn jacoco:report

# View coverage report
open target/site/jacoco/index.html
```

## 📊 Performance Characteristics

- **Space Complexity**: O(V + E) where V is vertices and E is edges
- **Add/Remove Operations**: O(1) average case
- **Path Finding**: O(V + E) using DFS
- **Cycle Detection**: O(V + E) using DFS
- **Connectivity Check**: O(V + E) using DFS

## 🛠️ Development

### Project Structure

```
src/
├── main/java/com/example/
│   ├── graph/
│   │   ├── UndirectedGraph.java      # Main graph implementation
│   │   ├── GraphFactory.java         # Factory methods for graph creation
│   │   └── examples/
│   │       ├── GraphExamples.java    # Basic usage examples
│   │       └── GraphDemo.java        # Advanced usage examples
│   └── GraphMain.java                # Main entry point
├── test/java/com/example/graph/
│   ├── UndirectedGraphTest.java      # Comprehensive test suite
│   └── GraphFactoryTest.java         # Factory method tests
├── pom.xml                           # Maven configuration
└── README.md                         # This file
```

### Available Maven Commands

```bash
mvn compile          # Compile the project
mvn test             # Run the test suite
mvn package          # Package the project
mvn clean            # Clean build artifacts
mvn jacoco:report    # Generate code coverage report
```

## 🎯 Use Cases

1. **Network Topology**: Representing computer networks, social networks
2. **Maze Generation**: Creating and solving mazes
3. **Dependency Graphs**: Modeling dependencies between components
4. **Game Development**: Representing game maps, character relationships
5. **Data Analysis**: Analyzing relationships in datasets
6. **Algorithm Visualization**: Demonstrating graph algorithms

## 🔧 Implementation Details

### Data Structure
- Uses `HashMap<T, HashSet<T>>` for adjacency list representation
- Maintains a separate `HashSet<T>` for all nodes
- Optimized for undirected graph operations

### Algorithms
- **Path Finding**: Depth-First Search (DFS)
- **Cycle Detection**: DFS with recursion stack tracking
- **Connectivity**: DFS traversal to count reachable nodes

### Type Safety
- Fully generic implementation supporting any node type
- Java generics for all operations
- Compile-time type checking for all operations

## 📄 License

MIT License - see [LICENSE](LICENSE) file for details.

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add some amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📞 Support

If you have any questions or need help, please:

1. Check the [documentation](README.md)
2. Look at the [examples](src/main/java/com/example/graph/examples/GraphExamples.java)
3. Run the [demo](src/main/java/com/example/graph/examples/GraphDemo.java)
4. Open an [issue](https://github.com/your-username/undirected-graph-ds-traversal-java/issues)

---

**Built with ❤️ using Java**


