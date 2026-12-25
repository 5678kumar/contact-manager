
package com.arul.contactmanager.service;

import com.arul.contactmanager.entity.Contact;
import com.arul.contactmanager.entity.ContactRelationship;
import com.arul.contactmanager.entity.ShortestPathResponse;
import com.arul.contactmanager.repository.ContactRepository;
import com.arul.contactmanager.repository.ContactRelationshipRepository;

import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class GraphService {

    private final ContactRepository contactRepository;
    private final ContactRelationshipRepository relationshipRepository;

    public GraphService(
            ContactRepository contactRepository,
            ContactRelationshipRepository relationshipRepository) {

        this.contactRepository = contactRepository;
        this.relationshipRepository = relationshipRepository;
    }

    // Build an undirected graph
    public Map<Long, Map<Long, Integer>> buildGraph() {

        Map<Long, Map<Long, Integer>> graph = new HashMap<>();

        List<Contact> contacts = contactRepository.findAll();

        for (Contact contact : contacts) {
            graph.put(contact.getId(), new HashMap<>());
        }

        List<ContactRelationship> relationships =
                relationshipRepository.findAll();

        for (ContactRelationship relationship : relationships) {

            Long contactA = relationship.getContactA().getId();
            Long contactB = relationship.getContactB().getId();

            int weight = relationship.getWeight();

            if (graph.containsKey(contactA)
                    && graph.containsKey(contactB)) {

                graph.get(contactA).put(contactB, weight);
                graph.get(contactB).put(contactA, weight);
            }
        }

        return graph;
    }

    // Breadth First Search
    public List<Long> bfs(Long startContactId) {

        Map<Long, Map<Long, Integer>> graph = buildGraph();

        if (!graph.containsKey(startContactId)) {
            throw new IllegalArgumentException("Contact not found.");
        }

        List<Long> result = new ArrayList<>();
        Queue<Long> queue = new LinkedList<>();
        Set<Long> visited = new HashSet<>();

        queue.add(startContactId);
        visited.add(startContactId);

        while (!queue.isEmpty()) {

            Long current = queue.poll();
            result.add(current);

            for (Long neighbour : graph.get(current).keySet()) {

                if (visited.add(neighbour)) {
                    queue.add(neighbour);
                }
            }
        }

        return result;
    }

    // Depth First Search
    public List<Long> dfs(Long startContactId) {

        Map<Long, Map<Long, Integer>> graph = buildGraph();

        if (!graph.containsKey(startContactId)) {
            throw new IllegalArgumentException("Contact not found.");
        }

        List<Long> result = new ArrayList<>();
        Set<Long> visited = new HashSet<>();
        Stack<Long> stack = new Stack<>();

        stack.push(startContactId);

        while (!stack.isEmpty()) {

            Long current = stack.pop();

            if (visited.add(current)) {

                result.add(current);

                for (Long neighbour : graph.get(current).keySet()) {

                    if (!visited.contains(neighbour)) {
                        stack.push(neighbour);
                    }
                }
            }
        }

        return result;
    }

    // Check whether a path exists
    public boolean hasPath(Long sourceId, Long destinationId) {

        Map<Long, Map<Long, Integer>> graph = buildGraph();

        if (!graph.containsKey(sourceId)
                || !graph.containsKey(destinationId)) {
            throw new IllegalArgumentException("Contact not found.");
        }

        Set<Long> visited = new HashSet<>();
        Stack<Long> stack = new Stack<>();

        stack.push(sourceId);

        while (!stack.isEmpty()) {

            Long current = stack.pop();

            if (current.equals(destinationId)) {
                return true;
            }

            if (visited.add(current)) {

                for (Long neighbour : graph.get(current).keySet()) {

                    if (!visited.contains(neighbour)) {
                        stack.push(neighbour);
                    }
                }
            }
        }

        return false;
    }

    // Count connected components
    public int countConnectedComponents() {

        Map<Long, Map<Long, Integer>> graph = buildGraph();

        Set<Long> visited = new HashSet<>();
        int count = 0;

        for (Long contactId : graph.keySet()) {

            if (!visited.contains(contactId)) {

                count++;

                Stack<Long> stack = new Stack<>();
                stack.push(contactId);

                while (!stack.isEmpty()) {

                    Long current = stack.pop();

                    if (visited.add(current)) {

                        for (Long neighbour :
                                graph.get(current).keySet()) {

                            if (!visited.contains(neighbour)) {
                                stack.push(neighbour);
                            }
                        }
                    }
                }
            }
        }

        return count;
    }

    // Detect cycle in an undirected graph
    public boolean hasCycle() {

        Map<Long, Map<Long, Integer>> graph = buildGraph();

        Set<Long> visited = new HashSet<>();

        for (Long contactId : graph.keySet()) {

            if (!visited.contains(contactId)) {

                Stack<Long> stack = new Stack<>();
                Map<Long, Long> parent = new HashMap<>();

                stack.push(contactId);
                parent.put(contactId, null);

                while (!stack.isEmpty()) {

                    Long current = stack.pop();

                    if (!visited.add(current)) {
                        continue;
                    }

                    for (Long neighbour :
                            graph.get(current).keySet()) {

                        if (!visited.contains(neighbour)) {

                            parent.put(neighbour, current);
                            stack.push(neighbour);

                        } else if (!neighbour.equals(parent.get(current))) {

                            return true;
                        }
                    }
                }
            }
        }

        return false;
    }

    // Dijkstra's shortest distances
    public Map<Long, Integer> dijkstra(Long startContactId) {

        Map<Long, Map<Long, Integer>> graph = buildGraph();

        if (!graph.containsKey(startContactId)) {
            throw new IllegalArgumentException("Contact not found.");
        }

        Map<Long, Integer> distance = new HashMap<>();

        for (Long contactId : graph.keySet()) {
            distance.put(contactId, Integer.MAX_VALUE);
        }

        distance.put(startContactId, 0);

        PriorityQueue<long[]> queue = new PriorityQueue<>(
                Comparator.comparingLong(entry -> entry[1])
        );

        queue.offer(new long[]{startContactId, 0});

        while (!queue.isEmpty()) {

            long[] current = queue.poll();

            Long currentId = current[0];
            long currentDistance = current[1];

            if (currentDistance != distance.get(currentId)) {
                continue;
            }

            for (Map.Entry<Long, Integer> edge :
                    graph.get(currentId).entrySet()) {

                Long neighbour = edge.getKey();
                int weight = edge.getValue();

                if (weight < 0) {
                    throw new IllegalArgumentException(
                            "Dijkstra requires non-negative weights."
                    );
                }

                long newDistance = currentDistance + weight;

                if (newDistance < distance.get(neighbour)) {

                    if (newDistance > Integer.MAX_VALUE) {
                        continue;
                    }

                    distance.put(neighbour, (int) newDistance);

                    queue.offer(new long[]{neighbour, newDistance});
                }
            }
        }

        return distance;
    }

    // Find shortest path between two contacts
    public List<Long> shortestPath(Long startId, Long destinationId) {

        Map<Long, Map<Long, Integer>> graph = buildGraph();

        if (!graph.containsKey(startId)
                || !graph.containsKey(destinationId)) {
            throw new IllegalArgumentException("Contact not found.");
        }

        Map<Long, Integer> distance = new HashMap<>();
        Map<Long, Long> parent = new HashMap<>();

        for (Long id : graph.keySet()) {
            distance.put(id, Integer.MAX_VALUE);
        }

        distance.put(startId, 0);

        PriorityQueue<long[]> queue = new PriorityQueue<>(
                Comparator.comparingLong(entry -> entry[1])
        );

        queue.offer(new long[]{startId, 0});

        while (!queue.isEmpty()) {

            long[] current = queue.poll();

            Long currentId = current[0];
            long currentDistance = current[1];

            if (currentDistance != distance.get(currentId)) {
                continue;
            }

            if (currentId.equals(destinationId)) {
                break;
            }

            for (Map.Entry<Long, Integer> edge :
                    graph.get(currentId).entrySet()) {

                Long neighbour = edge.getKey();
                int weight = edge.getValue();

                if (weight < 0) {
                    throw new IllegalArgumentException(
                            "Dijkstra requires non-negative weights."
                    );
                }

                long newDistance = currentDistance + weight;

                if (newDistance < distance.get(neighbour)
                        && newDistance <= Integer.MAX_VALUE) {

                    distance.put(neighbour, (int) newDistance);
                    parent.put(neighbour, currentId);

                    queue.offer(new long[]{neighbour, newDistance});
                }
            }
        }

        if (distance.get(destinationId) == Integer.MAX_VALUE) {
            return new ArrayList<>();
        }

        List<Long> path = new ArrayList<>();

        Long current = destinationId;

        while (current != null) {
            path.add(current);
            current = parent.get(current);
        }

        Collections.reverse(path);

        return path;
    }

    // Get shortest path names and total cost
    public ShortestPathResponse getShortestPathDetails(
            Long startId, Long destinationId) {

        List<Long> path = shortestPath(startId, destinationId);

        if (path.isEmpty()) {
            return new ShortestPathResponse(new ArrayList<>(), -1);
        }

        Map<Long, Map<Long, Integer>> graph = buildGraph();

        int totalCost = 0;

        for (int i = 0; i < path.size() - 1; i++) {

            Long current = path.get(i);
            Long next = path.get(i + 1);

            totalCost += graph.get(current).get(next);
        }

        List<String> names = path.stream()
                .map(id -> contactRepository.findById(id)
                        .orElseThrow(() ->
                                new IllegalArgumentException(
                                        "Contact not found."
                                ))
                        .getName())
                .collect(Collectors.toList());

        return new ShortestPathResponse(names, totalCost);
    }

    // Kruskal's Minimum Spanning Tree
    public List<ContactRelationship> kruskalMST() {

        List<ContactRelationship> edges =
                new ArrayList<>(relationshipRepository.findAll());

        edges.sort(
                Comparator.comparingInt(ContactRelationship::getWeight)
        );

        Map<Long, Map<Long, Integer>> graph = buildGraph();

        DisjointSet dsu = new DisjointSet();

        for (Long contactId : graph.keySet()) {
            dsu.makeSet(contactId);
        }

        List<ContactRelationship> mst = new ArrayList<>();

        for (ContactRelationship edge : edges) {

            Long contactA = edge.getContactA().getId();
            Long contactB = edge.getContactB().getId();

            if (!dsu.find(contactA).equals(dsu.find(contactB))) {

                mst.add(edge);

                dsu.union(contactA, contactB);
            }

            if (mst.size() == graph.size() - 1) {
                break;
            }
        }

        return mst;
    }

    // Prim's Minimum Spanning Tree
    public List<ContactRelationship> primMST(Long startContactId) {

        Map<Long, Map<Long, Integer>> graph = buildGraph();

        if (!graph.containsKey(startContactId)) {
            throw new IllegalArgumentException("Contact not found.");
        }

        Set<Long> visited = new HashSet<>();
        List<ContactRelationship> mst = new ArrayList<>();

        List<ContactRelationship> relationships =
                relationshipRepository.findAll();

        PriorityQueue<long[]> pq = new PriorityQueue<>(
                Comparator.comparingLong(edge -> edge[2])
        );

        visited.add(startContactId);

        for (Map.Entry<Long, Integer> neighbor :
                graph.get(startContactId).entrySet()) {

            pq.offer(new long[]{
                    startContactId,
                    neighbor.getKey(),
                    neighbor.getValue()
            });
        }

        while (!pq.isEmpty()) {

            long[] edge = pq.poll();

            Long from = edge[0];
            Long to = edge[1];

            if (visited.contains(to)) {
                continue;
            }

            visited.add(to);

            ContactRelationship relationship = relationships.stream()
                    .filter(r ->
                            (r.getContactA().getId().equals(from)
                                    && r.getContactB().getId().equals(to))
                                    ||
                                    (r.getContactA().getId().equals(to)
                                            && r.getContactB().getId().equals(from))
                    )
                    .min(Comparator.comparingInt(
                            ContactRelationship::getWeight
                    ))
                    .orElseThrow(() ->
                            new IllegalArgumentException(
                                    "Relationship not found."
                            ));

            mst.add(relationship);

            for (Map.Entry<Long, Integer> neighbor :
                    graph.get(to).entrySet()) {

                if (!visited.contains(neighbor.getKey())) {

                    pq.offer(new long[]{
                            to,
                            neighbor.getKey(),
                            neighbor.getValue()
                    });
                }
            }
        }

        return mst;
    }
}
