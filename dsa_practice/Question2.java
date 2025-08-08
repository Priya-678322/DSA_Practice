package dsa_practice;

import java.util.*;

class Edge {
    String to;
    int weight;

    public Edge(String to, int weight) {
        this.to = to;
        this.weight = weight;
    }
}

class MSTEdge implements Comparable<MSTEdge> {
    String from, to;
    int weight;

    public MSTEdge(String from, String to, int weight) {
        this.from = from;
        this.to = to;
        this.weight = weight;
    }

    public int compareTo(MSTEdge other) {
        return this.weight - other.weight;
    }

    public String toString() {
        return from + "-" + to + "(" + weight + ")";
    }
}

public class Question2{

    static Map<String, List<Edge>> graph = new HashMap<>();
    static Set<String> visited = new HashSet<>();

    public static void main(String[] args) {
        String[] computers = {"P", "Q", "R", "S", "T", "U"};
        addEdge("P", "Q", 4);
        addEdge("Q", "R", 1);
        addEdge("S", "T", 3);
        addEdge("T", "U", 2);

        int componentId = 1;
        for (String node : computers) {
            if (!visited.contains(node)) {
                List<MSTEdge> mstEdges = new ArrayList<>();
                int totalCost = primMST(node, mstEdges);

                System.out.println("Component " + componentId + ":");
                System.out.print("MST Edges: ");
                for (int i = 0; i < mstEdges.size(); i++) {
                    System.out.print(mstEdges.get(i));
                    if (i < mstEdges.size() - 1) System.out.print(", ");
                }
                System.out.println("\nTotal Cost: " + totalCost);
                componentId++;
                System.out.println();
            }
        }
    }

   
    static void addEdge(String from, String to, int weight) {
        graph.putIfAbsent(from, new ArrayList<>());
        graph.putIfAbsent(to, new ArrayList<>());

        graph.get(from).add(new Edge(to, weight));
        graph.get(to).add(new Edge(from, weight));
    }

    
    static int primMST(String start, List<MSTEdge> mstEdges) {
        PriorityQueue<MSTEdge> pq = new PriorityQueue<>();
        Set<String> localVisited = new HashSet<>();

        int totalCost = 0;
        localVisited.add(start);
        visited.add(start);

        for (Edge edge : graph.getOrDefault(start, new ArrayList<>())) {
            pq.offer(new MSTEdge(start, edge.to, edge.weight));
        }

        while (!pq.isEmpty()) {
            MSTEdge edge = pq.poll();

            if (localVisited.contains(edge.to)) continue;

            mstEdges.add(edge);
            totalCost += edge.weight;

            localVisited.add(edge.to);
            visited.add(edge.to);

            for (Edge neighbor : graph.getOrDefault(edge.to, new ArrayList<>())) {
                if (!localVisited.contains(neighbor.to)) {
                    pq.offer(new MSTEdge(edge.to, neighbor.to, neighbor.weight));
                }
            }
        }

        return totalCost;
    }
}

