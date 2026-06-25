package algorithms;

import datastructures.Graph;
import datastructures.Graph.Edge;

/**
 * Breadth First Search (BFS) for Graph Traversal.
 *
 * Explores all neighbor nodes at the present depth before
 * moving to nodes at the next depth level.
 *
 * Uses a queue (implemented with array) for level-order traversal.
 *
 * Time Complexity: O(V + E)
 * Space Complexity: O(V)
 */
public class BFS {

    /**
     * Performs BFS traversal from the given start vertex.
     * Uses an array-based queue to avoid java.util.Queue.
     */
    public static String traverse(Graph graph, int start) {
        int V = graph.getVertexCount();
        boolean[] visited = new boolean[V];
        int[] queue = new int[V];
        int front = 0, rear = 0;

        StringBuilder sb = new StringBuilder();
        visited[start] = true;
        queue[rear++] = start;

        while (front < rear) {
            int u = queue[front++];
            sb.append(graph.getLabel(u)).append(" -> ");

            Edge e = graph.getAdjList(u);
            while (e != null) {
                if (!visited[e.dest]) {
                    visited[e.dest] = true;
                    queue[rear++] = e.dest;
                }
                e = e.next;
            }
        }
        if (sb.length() > 0) sb.setLength(sb.length() - 4);
        return sb.toString();
    }
}
