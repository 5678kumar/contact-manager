
package com.arul.contactmanager.entity;

import java.util.List;

public class ShortestPathResponse {

    private List<String> path;
    private int totalCost;

    public ShortestPathResponse(List<String> path, int totalCost) {
        this.path = path;
        this.totalCost = totalCost;
    }

    public List<String> getPath() {
        return path;
    }

    public int getTotalCost() {
        return totalCost;
    }
}
