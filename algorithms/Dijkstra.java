package algorithms;

import datastructures.Graph;
import datastructures.Graph.Edge;

/**
 * Dijkstra's Shortest Path Algorithm.
 *
 * Finds the shortest path from a source vertex to all other vertices
 * in a weighted graph with non-negative edge weights.
 *
 * Time Complexity: O(V^2) with array-based implementation.
 * Space Complexity: O(V)
 */
public class Dijkstra {

    /**
     * Finds shortest path from src to dest.
     * Returns formatted string with path and distance.
     */
    public static String findShortestPath(Graph graph, int src, int dest) {
        int V = graph.getVertexCount();
        int[] dist = new int[V];
        int[] prev = new int[V];
        boolean[] visited = new boolean[V];

        for (int i = 0; i < V; i++) {
            dist[i] = Integer.MAX_VALUE;
            prev[i] = -1;
        }
        dist[src] = 0;

        for (int count = 0; count < V - 1; count++) {
            int u = minDistance(dist, visited);
            if (u == -1) break;
            visited[u] = true;
            Edge e = graph.getAdjList(u);
            while (e != null) {
                if (!visited[e.dest] && dist[u] != Integer.MAX_VALUE
                        && dist[u] + e.weight < dist[e.dest]) {
                    dist[e.dest] = dist[u] + e.weight;
                    prev[e.dest] = u;
                }
                e = e.next;
            }
        }

        StringBuilder result = new StringBuilder();
        result.append("Source: ").append(graph.getLabel(src)).append("\n");
        result.append("Destination: ").append(graph.getLabel(dest)).append("\n");
        result.append("Distance: ").append(dist[dest]).append("m\n");
        result.append("Path: ").append(buildPath(graph, prev, dest)).append("\n");
        return result.toString();
    }

    /**
     * Finds shortest paths from src to all other vertices.
     */
    public static String findAllShortestPaths(Graph graph, int src) {
        int V = graph.getVertexCount();
        int[] dist = new int[V];
        boolean[] visited = new boolean[V];

        for (int i = 0; i < V; i++) dist[i] = Integer.MAX_VALUE;
        dist[src] = 0;

        for (int count = 0; count < V - 1; count++) {
            int u = minDistance(dist, visited);
            if (u == -1) break;
            visited[u] = true;
            Edge e = graph.getAdjList(u);
            while (e != null) {
                if (!visited[e.dest] && dist[u] != Integer.MAX_VALUE
                        && dist[u] + e.weight < dist[e.dest]) {
                    dist[e.dest] = dist[u] + e.weight;
                }
                e = e.next;
            }
        }

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < V; i++) {
            result.append(graph.getLabel(i))
                   .append(": ").append(dist[i] == Integer.MAX_VALUE ? "INF" : dist[i] + "m")
                   .append("\n");
        }
        return result.toString();
    }

    /** Finds vertex with minimum distance among unvisited vertices. O(V). */
    private static int minDistance(int[] dist, boolean[] visited) {
        int min = Integer.MAX_VALUE, idx = -1;
        for (int v = 0; v < dist.length; v++) {
            if (!visited[v] && dist[v] <= min) {
                min = dist[v];
                idx = v;
            }
        }
        return idx;
    }

    /** Reconstructs path from prev array. */
    private static String buildPath(Graph graph, int[] prev, int dest) {
        if (prev[dest] == -1) return graph.getLabel(dest);
        return buildPath(graph, prev, prev[dest]) + " -> " + graph.getLabel(dest);
    }
}
