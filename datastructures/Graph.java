package datastructures;

/**
 * Graph using Adjacency List (custom linked list) for Hospital Departments.
 *
 * Departments:
 *   0 - ER
 *   1 - ICU
 *   2 - Ward A
 *   3 - Ward B
 *   4 - Laboratory
 *
 * Time Complexity:
 * - addEdge: O(1)
 * - BFS: O(V + E)
 * - DFS: O(V + E)
 * - Dijkstra: O(V^2)
 */
public class Graph {
    private int V;
    private Edge[] adj;
    private String[] labels;

    // Custom linked list node for adjacency
    public static class Edge {
        public int dest;
        public int weight;
        public Edge next;

        public Edge(int dest, int weight, Edge next) {
            this.dest = dest;
            this.weight = weight;
            this.next = next;
        }
    }

    public Graph(int V) {
        this.V = V;
        adj = new Edge[V];
        labels = new String[V];
    }

    public int getVertexCount() { return V; }

    public void setLabel(int v, String label) { labels[v] = label; }
    public String getLabel(int v) { return labels[v]; }

    /** Returns head of adjacency list for vertex v. */
    public Edge getAdjList(int v) { return adj[v]; }

    /** Adds undirected weighted edge. O(1). */
    public void addEdge(int u, int v, int weight) {
        adj[u] = new Edge(v, weight, adj[u]);
        adj[v] = new Edge(u, weight, adj[v]);
    }

    /** Displays the graph structure. O(V + E). */
    public String displayGraph() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < V; i++) {
            sb.append(labels[i]).append(" -> ");
            Edge e = adj[i];
            while (e != null) {
                sb.append(labels[e.dest]).append("(").append(e.weight).append("m) ");
                e = e.next;
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}
