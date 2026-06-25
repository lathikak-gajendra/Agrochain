package graph;

import java.util.LinkedList;
import java.util.Queue;

public class BFS {

    public void bfsTraversal(Graph graph, int start) {

        boolean[] visited =
                new boolean[graph.getVertices()];

        Queue<Integer> queue = new LinkedList<>();

        visited[start] = true;

        queue.offer(start);

        System.out.println("\nBFS Traversal");

        while (!queue.isEmpty()) {

            int vertex = queue.poll();

            System.out.print(vertex + " ");

            for (int neighbour :
                    graph.getAdjacencyList().get(vertex)) {

                if (!visited[neighbour]) {

                    visited[neighbour] = true;

                    queue.offer(neighbour);

                }

            }

        }

        System.out.println();

    }

}