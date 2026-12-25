
package com.arul.contactmanager.service;

import java.util.*;

public class WeightedContactNetwork {

    private final Map<String, Map<String, Integer>> graph =
            new HashMap<>();

    // Add a weighted relationship
    public void addRelationship(
            String contact1, String contact2, int weight) {

        graph.putIfAbsent(contact1, new HashMap<>());
        graph.putIfAbsent(contact2, new HashMap<>());

        graph.get(contact1).put(contact2, weight);
        graph.get(contact2).put(contact1, weight);
    }

    // Find shortest distances using Dijkstra
    public void dijkstra(String start) {

        if (!graph.containsKey(start)) {
            System.out.println("Contact not found");
            return;
        }

        Map<String, Integer> distance = new HashMap<>();

        for (String contact : graph.keySet()) {
            distance.put(contact, Integer.MAX_VALUE);
        }

        distance.put(start, 0);

        PriorityQueue<String> queue =
                new PriorityQueue<>(
                        Comparator.comparingInt(distance::get)
                );

        queue.add(start);

        while (!queue.isEmpty()) {

            String current = queue.poll();

            for (Map.Entry<String, Integer> entry :
                    graph.get(current).entrySet()) {

                String neighbor = entry.getKey();
                int weight = entry.getValue();

                if (distance.get(current) != Integer.MAX_VALUE
                        && distance.get(current) + weight
                        < distance.get(neighbor)) {

                    distance.put(
                            neighbor,
                            distance.get(current) + weight
                    );

                    queue.add(neighbor);
                }
            }
        }

        System.out.println("Shortest distances from " + start);

        for (String contact : distance.keySet()) {

            System.out.println(
                    contact + " = " +
                            (distance.get(contact) == Integer.MAX_VALUE
                                    ? "Unreachable"
                                    : distance.get(contact))
            );
        }
    }

    public static void main(String[] args) {

        WeightedContactNetwork network =
                new WeightedContactNetwork();

        network.addRelationship("Vijay", "Arun", 4);
        network.addRelationship("Vijay", "Kumar", 10);
        network.addRelationship("Arun", "Rahul", 2);
        network.addRelationship("Kumar", "Rahul", 3);

        network.dijkstra("Vijay");
    }
}
