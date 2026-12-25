
package com.arul.contactmanager.controller;

import com.arul.contactmanager.service.GraphService;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/graph")
public class GraphController {

    private final GraphService graphService;

    public GraphController(GraphService graphService) {
        this.graphService = graphService;
    }

    @GetMapping
    public Map<Long, Map<Long, Integer>> getGraph() {
        return graphService.buildGraph();
    }

    @GetMapping("/bfs/{contactId}")
    public java.util.List<Long> runBFS(
            @PathVariable Long contactId) {

        return graphService.bfs(contactId);
    }

    @GetMapping("/dfs/{contactId}")
    public java.util.List<Long> runDFS(
            @PathVariable Long contactId) {

        return graphService.dfs(contactId);
    }

    @GetMapping("/path")
    public boolean checkPath(
            @RequestParam Long sourceId,
            @RequestParam Long destinationId) {

        return graphService.hasPath(sourceId, destinationId);
    }

    @GetMapping("/components")
    public int getConnectedComponents() {
        return graphService.countConnectedComponents();
    }

    @GetMapping("/cycle")
    public boolean checkCycle() {
        return graphService.hasCycle();
    }

    @GetMapping("/dijkstra/{contactId}")
    public java.util.Map<Long, Integer> getShortestDistances(
            @PathVariable Long contactId) {

        return graphService.dijkstra(contactId);
    }


    @GetMapping("/shortest-path")
    public com.arul.contactmanager.entity.ShortestPathResponse
    getShortestPath(
            @RequestParam Long sourceId,
            @RequestParam Long destinationId) {

        return graphService.getShortestPathDetails(
                sourceId, destinationId);
    }

    @GetMapping("/mst/kruskal")
    public java.util.List<com.arul.contactmanager.entity.ContactRelationship>
    getMinimumSpanningTree() {

        return graphService.kruskalMST();
    }

    @GetMapping("/mst/prim/{contactId}")
    public java.util.List<com.arul.contactmanager.entity.ContactRelationship>
    getPrimMST(@PathVariable Long contactId) {
        return graphService.primMST(contactId);
    }
}
