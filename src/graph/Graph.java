package graph;

import java.util.ArrayList;
import java.util.LinkedList;

public class Graph {

    private int vertices;
    private ArrayList<LinkedList<Integer>> adjacencyList;

    public Graph(int vertices) {

        this.vertices = vertices;

        adjacencyList = new ArrayList<>();

        for (int i = 0; i < vertices; i++) {

            adjacencyList.add(new LinkedList<>());

        }

    }

    // Add Edge
    public void addEdge(int source, int destination) {

        adjacencyList.get(source).add(destination);
        adjacencyList.get(destination).add(source);

    }

    // Get Adjacency List
    public ArrayList<LinkedList<Integer>> getAdjacencyList() {

        return adjacencyList;

    }

    public int getVertices() {

        return vertices;

    }

}