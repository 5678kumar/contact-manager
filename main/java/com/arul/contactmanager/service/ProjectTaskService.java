
package com.arul.contactmanager.service;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class ProjectTaskService {

    private final Map<String, List<String>> graph =
            new HashMap<>();

    public void addTask(String task) {
        graph.putIfAbsent(task, new ArrayList<>());
    }

    public void addDependency(String task, String dependentTask) {

        addTask(task);
        addTask(dependentTask);

        // task must happen before dependentTask
        graph.get(task).add(dependentTask);
    }

    public List<String> getTaskOrder() {

        Map<String, Integer> indegree = new HashMap<>();

        for (String task : graph.keySet()) {
            indegree.put(task, 0);
        }

        for (String task : graph.keySet()) {
            for (String dependent : graph.get(task)) {
                indegree.put(
                        dependent,
                        indegree.get(dependent) + 1
                );
            }
        }

        Queue<String> queue = new LinkedList<>();

        for (String task : indegree.keySet()) {
            if (indegree.get(task) == 0) {
                queue.offer(task);
            }
        }

        List<String> result = new ArrayList<>();

        while (!queue.isEmpty()) {

            String current = queue.poll();
            result.add(current);

            for (String dependent : graph.get(current)) {

                indegree.put(
                        dependent,
                        indegree.get(dependent) - 1
                );

                if (indegree.get(dependent) == 0) {
                    queue.offer(dependent);
                }
            }
        }

        if (result.size() != graph.size()) {
            throw new IllegalStateException(
                    "Task dependencies contain a cycle."
            );
        }

        return result;
    }
}
