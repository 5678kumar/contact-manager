
package com.arul.contactmanager.service;

import java.util.HashMap;
import java.util.Map;

public class DisjointSet {

    private final Map<Long, Long> parent = new HashMap<>();
    private final Map<Long, Integer> rank = new HashMap<>();

    public void makeSet(Long id) {
        parent.put(id, id);
        rank.put(id, 0);
    }

    public Long find(Long id) {

        if (!parent.get(id).equals(id)) {
            parent.put(id, find(parent.get(id)));
        }

        return parent.get(id);
    }

    public void union(Long first, Long second) {

        Long rootFirst = find(first);
        Long rootSecond = find(second);

        if (rootFirst.equals(rootSecond)) {
            return;
        }

        if (rank.get(rootFirst) < rank.get(rootSecond)) {
            parent.put(rootFirst, rootSecond);
        } else if (rank.get(rootFirst) > rank.get(rootSecond)) {
            parent.put(rootSecond, rootFirst);
        } else {
            parent.put(rootSecond, rootFirst);
            rank.put(rootFirst, rank.get(rootFirst) + 1);
        }
    }
}
