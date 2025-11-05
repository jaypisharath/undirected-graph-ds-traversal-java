#!/bin/bash

# Simple build script for the Java Graph project
# This script compiles the project without requiring Maven

echo "🔨 Building Undirected Graph Data Structure (Java)"
echo "================================================="

# Create directories
mkdir -p target/classes
mkdir -p target/test-classes

# Compile main source files in correct order
echo "Compiling main source files..."
# First compile the core graph classes
javac -d target/classes src/main/java/com/example/graph/UndirectedGraph.java
javac -cp target/classes -d target/classes src/main/java/com/example/graph/GraphFactory.java

# Then compile examples (they depend on the core classes)
javac -cp target/classes -d target/classes src/main/java/com/example/graph/examples/*.java

# Finally compile the main class
javac -cp target/classes -d target/classes src/main/java/com/example/GraphMain.java

if [ $? -eq 0 ]; then
    echo "✅ Main compilation successful!"
else
    echo "❌ Main compilation failed!"
    exit 1
fi

# Compile test files (if JUnit is available)
echo "Compiling test files..."
if command -v javac &> /dev/null; then
    # Try to find JUnit jar files
    JUNIT_JAR=""
    if [ -f "/usr/share/java/junit-platform-console-standalone.jar" ]; then
        JUNIT_JAR="/usr/share/java/junit-platform-console-standalone.jar"
    elif [ -f "/opt/homebrew/lib/junit-platform-console-standalone.jar" ]; then
        JUNIT_JAR="/opt/homebrew/lib/junit-platform-console-standalone.jar"
    fi
    
    if [ -n "$JUNIT_JAR" ]; then
        javac -cp "$JUNIT_JAR:target/classes" -d target/test-classes src/test/java/com/example/graph/*.java
        if [ $? -eq 0 ]; then
            echo "✅ Test compilation successful!"
        else
            echo "⚠️  Test compilation failed (JUnit not found or incompatible)"
        fi
    else
        echo "⚠️  JUnit not found, skipping test compilation"
    fi
fi

echo ""
echo "🎯 Build complete! You can now run:"
echo "  java -cp target/classes com.example.GraphMain"
echo "  java -cp target/classes com.example.GraphMain examples"
echo "  java -cp target/classes com.example.GraphMain demo"
echo "  java -cp target/classes com.example.GraphMain both"
echo ""
echo "📁 Compiled files are in target/classes/"
