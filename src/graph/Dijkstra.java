package graph;

import java.util.Arrays;

public class Dijkstra {

    public void shortestPath(int[][] graph,
                             int source) {

        int vertices = graph.length;

        int[] distance = new int[vertices];

        boolean[] visited =
                new boolean[vertices];

        Arrays.fill(distance,
                Integer.MAX_VALUE);

        distance[source] = 0;

        for (int i = 0; i < vertices - 1; i++) {

            int u = minimumDistance(distance,
                    visited);

            visited[u] = true;

            for (int v = 0; v < vertices; v++) {

                if (!visited[v]
                        && graph[u][v] != 0
                        && distance[u] != Integer.MAX_VALUE
                        && distance[u] + graph[u][v]
                        < distance[v]) {

                    distance[v] =
                            distance[u] + graph[u][v];

                }

            }

        }

        System.out.println("\nShortest Distance");

        for (int i = 0; i < vertices; i++) {

            System.out.println(source
                    + " -> "
                    + i
                    + " = "
                    + distance[i]);

        }

    }

    private int minimumDistance(int[] distance,
                                boolean[] visited) {

        int min = Integer.MAX_VALUE;

        int index = -1;

        for (int i = 0; i < distance.length; i++) {

            if (!visited[i]
                    && distance[i] <= min) {

                min = distance[i];

                index = i;

            }

        }

        return index;

    }

}