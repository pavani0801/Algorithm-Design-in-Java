/*
 * file: GRAPH.java
 * author:Pavani
 * course: CMPT 435
 * assignment: Assignment 8
 *Date:-20-11-2024
 * This file contains the skeleton code of
 * Graph
 */
import java.util.LinkedList;
import java.util.Random;
import java.util.Stack;

public class Graph {

    private int[][] edges; // adjacency matrix
    private LinkedList<Integer>[] adjlist; // adjacency list
    private Object[] labels; // vertex label, i.e, vertex 0, its label = "A", vertex 1, its label = "B"

    public Graph(int n) {
        // n: size of nodes
        edges = new int[n][n];
        adjlist = new LinkedList[n];
        for (int i = 0; i < n; i++) {
            adjlist[i] = new LinkedList<>();
        }
        labels = new Object[n];
    }

    public void setLabel(int vertex, Object label) {
        labels[vertex] = label;
    }

    public Object getLabel(int vertex) {
        return labels[vertex];
    }

    public int size() {
        return edges.length;
    }

    public void addEdge(int source, int target, int w) {
        edges[source][target] = w;
    }

    public boolean isEdge(int source, int target) {
        return edges[source][target] > 0;
    }

    public void removeEdge(int source, int target) {
        edges[source][target] = 0;
    }

    public int getWeight(int source, int target) {
        return edges[source][target];
    }

    public int[] neighbors(int vertex) {
        int count = 0;
        for (int i = 0; i < edges[vertex].length; i++) {
            if (edges[vertex][i] > 0)
                count++;
        }
        int[] answer = new int[count];
        count = 0;
        for (int i = 0; i < edges[vertex].length; i++) {
            if (edges[vertex][i] > 0)
                answer[count++] = i;
        }
        return answer;
    }

    public int getUnvisitedNeighbor(int vertex, boolean[] visited) {
        for (int i = 0; i < edges[vertex].length; i++) {
            if (edges[vertex][i] > 0 && !visited[i])
                return i;
        }
        return -1;
    }

    public void getAdjList() {
        for (int i = 0; i < edges.length; i++) {
            for (int j = 0; j < edges[i].length; j++) {
                if (edges[i][j] > 0) {
                    adjlist[i].add(j);
                }
            }
        }
    }

    public void print() {
        // Print adjacency list
        int n = edges.length;
        for (int i = 0; i < n; i++) {
            System.out.println("Vertex " + i + ":" + adjlist[i].toString());
        }


    }



    public void dfs() {
        Stack<Integer> stack = new Stack<>();
        boolean[] visited = new boolean[size()];
        Random random = new Random();

        // Randomly select the start vertex
        int start = random.nextInt(size());  // Generates a random index between 0 and (size() - 1)

        System.out.println("Starting DFS from vertex: " + labels[start]);
        stack.push(start);
        visited[start] = true;
        System.out.print(labels[start] + " ");  // Print the label of the starting vertex

        // DFS traversal using stack
        while (!stack.isEmpty()) {
            int u = stack.peek();
            int w = getUnvisitedNeighbor(u, visited);  // Get an unvisited neighbor

            if (w != -1) {
                visited[w] = true;  // Mark neighbor as visited
                stack.push(w);  // Push the neighbor onto the stack
                System.out.print(labels[w] + " ");  // Print the label of the neighbor
            } else {
                stack.pop();  // Pop the current vertex from the stack if no unvisited neighbor
            }
        }
        System.out.println();  // Newline after DFS traversal is complete
    }



    public static void main(String args[]) {
        final Graph t = new Graph(6);
        t.setLabel(0, "A");
        t.setLabel(1, "B");
        t.setLabel(2, "C");
        t.setLabel(3, "D");
        t.setLabel(4, "E");
        t.setLabel(5, "F");
        t.addEdge(0, 1, 1);
        t.addEdge(0, 5, 1);
        t.addEdge(1, 2, 1);
        t.addEdge(1, 3, 1);
        t.addEdge(1, 5, 1);
        t.addEdge(2, 3, 1);
        t.addEdge(4, 3, 1);
        t.addEdge(4, 2, 1);
        t.addEdge(5, 4, 1);

        t.getAdjList();
        t.print();
        t.dfs();
    }
}
