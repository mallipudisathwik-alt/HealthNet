package service;

import algorithms.BFS;
import algorithms.DFS;
import algorithms.Dijkstra;
import datastructures.Graph;

public class RoutingService {
    private Graph graph;

    public RoutingService() {
        graph = new Graph(5);
        graph.setLabel(0, "ER");
        graph.setLabel(1, "ICU");
        graph.setLabel(2, "Ward A");
        graph.setLabel(3, "Ward B");
        graph.setLabel(4, "Laboratory");

        graph.addEdge(0, 1, 20);
        graph.addEdge(0, 2, 50);
        graph.addEdge(1, 2, 15);
        graph.addEdge(1, 3, 30);
        graph.addEdge(1, 4, 40);
        graph.addEdge(2, 3, 10);
        graph.addEdge(2, 4, 25);
        graph.addEdge(3, 4, 20);
    }

    public Graph getGraph() { return graph; }

    public String displayGraph() {
        return graph.displayGraph();
    }

    public String bfsTraversal(int start) {
        return BFS.traverse(graph, start);
    }

    public String dfsTraversal(int start) {
        return DFS.traverse(graph, start);
    }

    public String shortestPath(int src, int dest) {
        return Dijkstra.findShortestPath(graph, src, dest);
    }

    public String allShortestPaths(int src) {
        return Dijkstra.findAllShortestPaths(graph, src);
    }
}
