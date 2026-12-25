
package com.arul.contactmanager.service;

import java.util.*;

public class ContactNetworkService {

    private final Map<String, List<String>> graph =
            new LinkedHashMap<>();

    // Add a contact to the network
    public void addContact(String name) {
        graph.putIfAbsent(name, new ArrayList<>());
    }

    // Create a two-way relationship
    public void addRelationship(String name1, String name2) {

        addContact(name1);
        addContact(name2);

        graph.get(name1).add(name2);
        graph.get(name2).add(name1);
    }

    // BFS: Explore connections level by level
    public void bfs(String start) {

        if (!graph.containsKey(start)) {
            System.out.println("Contact not found");
            return;
        }

        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        queue.add(start);
        visited.add(start);

        while (!queue.isEmpty()) {

            String current = queue.poll();

            System.out.print(current + " ");

            for (String neighbor : graph.get(current)) {

                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }

        System.out.println();
    }

    // DFS: Explore one path deeply
    public void dfs(String current, Set<String> visited) {

        if (!graph.containsKey(current) ||
                visited.contains(current)) {
            return;
        }

        visited.add(current);
        System.out.print(current + " ");

        for (String neighbor : graph.get(current)) {
            dfs(neighbor, visited);
        }
    }

    public static void main(String[] args) {

        ContactNetworkService network =
                new ContactNetworkService();

        network.addRelationship("Vijay", "Arun");
        network.addRelationship("Arun", "Rahul");
        network.addRelationship("Vijay", "Kumar");
        network.addRelationship("Kumar", "Priya");

        System.out.println("BFS:");
        network.bfs("Vijay");

        System.out.println("DFS:");
        network.dfs("Vijay", new HashSet<>());
    }
}
