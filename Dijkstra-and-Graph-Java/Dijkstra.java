/*
 * file: Dijkstra.java
 * author:Pavani
 * course: CMPT 435
 * assignment: Assignment 9
 *Date:-02-12-2024
 * This file contains the skeleton code of
 * Dijkstra.
 */
import java.util.ArrayList;

public class Dijkstra {

    // Dijkstra's algorithm to find shortest path from source vertex s to all other nodes in a weighted graph G
    public static int[] dijkstra(WeightedGraph G, int s) {
        int[] d = new int[G.size()]; // Estimated shortest distance from source vertex s to v
        int[] pred = new int[G.size()]; // Preceding node of v in the shortest path
        boolean[] ST = new boolean[G.size()]; // Shortest path tree  for each vertex
        // ST[]: shortest path tree rooted at the source vertex s
        // ST[v] is true if v has been added to the shorest path tree rooted at s, false otherwise
        // The tree is empty initially, therefore every element false initially

        // Initialize distances to "infinity" and predecessors to -1
        for (int i = 0; i < d.length; i++) {
            d[i] = Integer.MAX_VALUE; // Set all distances to infinity
            pred[i] = -1; // No predecessor initially
        }
        d[s] = 0; // Distance to source vertex itself is 0
        /*
		Complete the method here to find the shorest path from s to every other vertex in the graph
		Return the array pred[]
		Hint: Follow the pseudocode of Dijkstra's algorithm in the slides
		*/

        // Main loop: process all vertices
        for (int i = 0; i < G.size(); i++) {
            int u = minVertex(d, ST); // Get the vertex with the smallest distance that is not yet processed
            if (u == -1) break; // If no reachable vertex is found, break
            ST[u] = true; // Add vertex u to the shortest path tree

            // Update distances to neighbors of u
            int[] neighbors = G.neighbors(u);
            for (int v : neighbors) {
                int newDist = d[u] + G.getWeight(u, v); // Calculate potential new distance
                if (!ST[v] && newDist < d[v]) {
                    d[v] = newDist; // Update distance if the new path is shorter
                    pred[v] = u; // Update predecessor for vertex v
                }
            }
        }

        return pred; // Return the predecessor array
    }

    // Helper method to find the vertex with the smallest distance
    private static int minVertex(int[] d, boolean[] ST) {
        // find a vertex v that has NOT been added to the shortest path tree ST, and has the minimum estimated distance d[v]
        int x = Integer.MAX_VALUE;
        int v = -1; // graph not connected, or all vertices have been added to the shortest path tree

        for (int i = 0; i < d.length; i++) {
            // examine nodes one by one
            if (!ST[i] && d[i] < x) { // Vertex i has NOT been added to the shortest path tree yet, and has a smaller estimated distance to s
                v = i;
                x = d[i];
            }
        }

        return v;
    }

    // Method to print the shortest path from source to destination
    public static void printPath(WeightedGraph G, int[] pred, int s, int e) {
        ArrayList<Object> path = new ArrayList<>();
        int x = e;
        while (x != s) {
            path.add(0, G.getLabel(x)); // Add the node to the front of the path/list
            x = pred[x]; // Move to the predecessor node on the path
        }
        path.add(0, G.getLabel(s)); // Add the source vertex to the front of the list/path
        System.out.println(path);
    }
}