package dsa_practice;

import java.util.*;

class Track implements Comparable<Track> {
    String city1, city2;
    int cost;

    public Track(String city1, String city2, int cost) {
        this.city1 = city1;
        this.city2 = city2;
        this.cost = cost;
    }

    
    public int compareTo(Track other) {
        return Integer.compare(this.cost, other.cost);
    }

    
    public String toString() {
        return city1 + "-" + city2 + " (" + cost + ")";
    }
}

class DisjointSet {
    private Map<String, String> parent = new HashMap<>();

    public void makeSet(Set<String> cities) {
        for (String city : cities) {
            parent.put(city, city);
        }
    }

    public String find(String city) {
        if (!parent.get(city).equals(city)) {
            parent.put(city, find(parent.get(city))); // path compression
        }
        return parent.get(city);
    }

    public boolean union(String city1, String city2) {
        String root1 = find(city1);
        String root2 = find(city2);
        if (root1.equals(root2)) return false; // already in same set
        parent.put(root1, root2);
        return true;
    }
}

public class Question3 {

    public static void main(String[] args) {
       
        Set<String> cities1 = new HashSet<>(Arrays.asList("A", "B", "C", "D"));
        List<Track> tracks1 = Arrays.asList(
            new Track("A", "B", 1),
            new Track("A", "C", 3),
            new Track("B", "C", 2),
            new Track("B", "D", 4),
            new Track("C", "D", 5)
        );
        System.out.println("Test Case 1:");
        findMST(cities1, tracks1);

       
    }

    public static void findMST(Set<String> cities, List<Track> tracks) {
        DisjointSet ds = new DisjointSet();
        ds.makeSet(cities);

        List<Track> mst = new ArrayList<>();
        int totalCost = 0;

        Collections.sort(tracks); // Sort by cost

        for (Track track : tracks) {
            if (ds.union(track.city1, track.city2)) {
                mst.add(track);
                totalCost += track.cost;
            }
        }

        System.out.println("Selected Tracks in MST:");
        for (Track t : mst) {
            System.out.println(t);
        }
        System.out.println("Total Minimum Cost = " + totalCost);
    }
}
