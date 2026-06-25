package algorithms;

import datastructures.Graph;
import datastructures.Graph.Edge;

/**
 * Depth First Search (DFS) for Graph Traversal.
 *
 * Explores as far as possible along each branch before backtracking.
 *
 * Uses recursion (implicit stack) for traversal.
 *
 * Time Complexity: O(V + E)
 * Space Complexity: O(V)
 */
public class DFS {

    /**
     * Performs DFS traversal from the given start vertex.
     * Recursive implementation.
     */
    public static String traverse(Graph graph, int start) {
        int V = graph.getVertexCount();
        boolean[] visited = new boolean[V];
        StringBuilder sb = new StringBuilder();
        dfsRec(graph, start, visited, sb);
        if (sb.length() > 0) sb.setLength(sb.length() - 4);
        return sb.toString();
    }

    private static void dfsRec(Graph graph, int v, boolean[] visited, StringBuilder sb) {
        visited[v] = true;
        sb.append(graph.getLabel(v)).append(" -> ");
        Edge e = graph.getAdjList(v);
        while (e != null) {
            if (!visited[e.dest]) {
                dfsRec(graph, e.dest, visited, sb);
            }
            e = e.next;
        }
    }
}
