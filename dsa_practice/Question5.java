package dsa_practice;

import java.util.*;

public class Question5 {

static class Edge {
    char node, parent;
    int weight;

    Edge(char node, char parent, int weight) {
        this.node = node;
        this.parent = parent;
        this.weight = weight;
    }
}

public static void main(String[] args) {
    int V = 6;
    Map<Character, List<Edge>> graph = new HashMap<>();

   
    for (char c = 'a'; c < 'a' + V; c++) {
        graph.put(c, new ArrayList<>());
    }

    
    addEdge(graph, 'a', 'b', 2);
    addEdge(graph, 'a', 'c', 3);
    addEdge(graph, 'b', 'c', 1);
    addEdge(graph, 'b', 'd', 4);
    addEdge(graph, 'c', 'd', 5);
    addEdge(graph, 'c', 'e', 6);
    addEdge(graph, 'd', 'e', 7);

   
    prim(graph, 'a');
}


static void addEdge(Map<Character, List<Edge>> graph, char u, char v, int w) {
    graph.get(u).add(new Edge(v, u, w));
    graph.get(v).add(new Edge(u, v, w));
}


static void prim(Map<Character, List<Edge>> graph, char start) {
    Set<Character> visited = new HashSet<>();
    PriorityQueue<Edge> pq = new PriorityQueue<>(Comparator.comparingInt(e -> e.weight));
    pq.offer(new Edge(start, '-', 0));

    int totalCost = 0;

    System.out.println("Minimum Spanning Tree (MST) Edges:");

    while (!pq.isEmpty()) {
        Edge curr = pq.poll();

        if (visited.contains(curr.node)) continue;

        visited.add(curr.node);

        if (curr.parent != '-') {
            System.out.println(curr.parent + " - " + curr.node + " (cost = " + curr.weight + ")");
            totalCost += curr.weight;
        }

        for (Edge neighbor : graph.get(curr.node)) {
            if (!visited.contains(neighbor.node)) {
                pq.offer(new Edge(neighbor.node, curr.node, neighbor.weight));
            }
        }
    }

    System.out.println("Total Minimum Cost: " + totalCost);
}
}
