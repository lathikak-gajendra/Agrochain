package graph;

public class DFS {

    public void dfsTraversal(Graph graph, int start) {

        boolean[] visited =
                new boolean[graph.getVertices()];

        System.out.println("\nDFS Traversal");

        dfs(graph, start, visited);

        System.out.println();

    }

    private void dfs(Graph graph,
                     int vertex,
                     boolean[] visited) {

        visited[vertex] = true;

        System.out.print(vertex + " ");

        for (int neighbour :
                graph.getAdjacencyList().get(vertex)) {

            if (!visited[neighbour]) {

                dfs(graph,
                        neighbour,
                        visited);

            }

        }

    }

}