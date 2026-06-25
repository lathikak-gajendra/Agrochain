package graph;

public class FloydWarshall {

    private static final int INF = 99999;

    public void shortestPaths(int[][] graph) {

        int vertices = graph.length;

        int[][] distance =
                new int[vertices][vertices];

        for (int i = 0; i < vertices; i++) {

            for (int j = 0; j < vertices; j++) {

                distance[i][j] = graph[i][j];

            }

        }

        for (int k = 0; k < vertices; k++) {

            for (int i = 0; i < vertices; i++) {

                for (int j = 0; j < vertices; j++) {

                    if (distance[i][k]
                            + distance[k][j]
                            < distance[i][j]) {

                        distance[i][j] =
                                distance[i][k]
                                + distance[k][j];

                    }

                }

            }

        }

        System.out.println("\nAll Pair Shortest Paths");

        for (int i = 0; i < vertices; i++) {

            for (int j = 0; j < vertices; j++) {

                if (distance[i][j] == INF) {

                    System.out.print("INF ");

                }

                else {

                    System.out.print(distance[i][j]
                            + " ");

                }

            }

            System.out.println();

        }

    }

}