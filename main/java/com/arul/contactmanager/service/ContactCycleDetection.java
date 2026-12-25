
package com.arul.contactmanager.service;

import java.util.*;

public class ContactCycleDetection {

    private final Map<String, List<String>> graph =
            new HashMap<>();

    public void addContact(String name) {
        graph.putIfAbsent(name, new ArrayList<>());
    }

    public void addRelationship(String a, String b) {

        addContact(a);
        addContact(b);

        graph.get(a).add(b);
        graph.get(b).add(a);
    }

    private boolean hasCycle(
            String current,
            String parent,
            Set<String> visited) {

        visited.add(current);

        for (String neighbor : graph.get(current)) {

            if (!visited.contains(neighbor)) {

                if (hasCycle(neighbor, current, visited)) {
                    return true;
                }

            } else if (!neighbor.equals(parent)) {

                return true;
            }
        }

        return false;
    }

    public boolean containsCycle() {

        Set<String> visited = new HashSet<>();

        for (String contact : graph.keySet()) {

            if (!visited.contains(contact)) {

                if (hasCycle(contact, null, visited)) {
                    return true;
                }
            }
        }

        return false;
    }

    public static void main(String[] args) {

        ContactCycleDetection network =
                new ContactCycleDetection();

        network.addRelationship("Vijay", "Arun");
        network.addRelationship("Arun", "Rahul");
        network.addRelationship("Rahul", "Vijay");

        System.out.println(
                "Cycle exists: " + network.containsCycle()
        );
    }
}
