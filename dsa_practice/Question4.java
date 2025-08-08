package dsa_practice;

import java.util.*;

public class Question4 {

public static List<String> broadcastFrom(String startNode, Map<String, List<String>> network) {
    Queue<String> queue = new LinkedList<>();
    Set<String> visited = new HashSet<>();
    List<String> order = new ArrayList<>();

    queue.offer(startNode);
    visited.add(startNode);

    while (!queue.isEmpty()) {
        String current = queue.poll();
        order.add(current);

        for (String neighbor : network.getOrDefault(current, new ArrayList<>())) {
            if (!visited.contains(neighbor)) {
                visited.add(neighbor);
                queue.offer(neighbor);
            }
        }
    }

    return order;
}


public static void addConnection(Map<String, List<String>> network, String a, String b) {
    network.computeIfAbsent(a, k -> new ArrayList<>()).add(b);
    network.computeIfAbsent(b, k -> new ArrayList<>()).add(a);
}

public static void main(String[] args) {
    
    Map<String, List<String>> network = new HashMap<>();

    addConnection(network, "A", "B");
    addConnection(network, "A", "C");
    addConnection(network, "B", "D");

   
    List<String> broadcastOrder = broadcastFrom("A", network);

   
    System.out.println("Broadcast Order: " + String.join(", ", broadcastOrder));
}
}