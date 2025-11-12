#!/bin/bash

# This script runs performance benchmarks for the recommendation algorithms.

# Define the Java classpath
CLASSPATH="target/ecommerce-recommendation-engine-1.0-SNAPSHOT.jar:lib/*"

# Define the main class to run benchmarks
MAIN_CLASS="com.example.recommender.benchmarks.BenchmarkRunner"

# Run the benchmark
java -cp $CLASSPATH $MAIN_CLASS

# Output the results
echo "Benchmarking completed. Check the benchmark-results.md for details."