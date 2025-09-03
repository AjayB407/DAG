package org.ipac.graph;

import java.util.*;

public class Graph {
    private final Map<Vertex, List<Vertex>> adj = new HashMap<Vertex, List<Vertex>>();
    private final Map<Vertex, Integer> indegree = new HashMap<Vertex, Integer>();

    public void addVertex(Vertex v) {
        adj.computeIfAbsent(v, k -> new ArrayList<>());
        indegree.putIfAbsent(v, 0);
    }

    public void addEdge(Edge e) {
        addVertex(e.from());
        addVertex(e.to());
        adj.get(e.from()).add(e.to());
        indegree.put(e.to(), indegree.get(e.to()) + 1);
    }

    public Set<Vertex> vertices() { return adj.keySet(); }

    public List<Vertex> neighbors(Vertex v) { return adj.getOrDefault(v, List.of()); }

    public List<Vertex> topologicalOrderOrThrow() {
        Map<Vertex, Integer> indeg = new HashMap<>(indegree);
        ArrayDeque<Vertex> q = new ArrayDeque<>();
        for (Vertex v : vertices()) {
            if (indeg.getOrDefault(v, 0) == 0) q.add(v);
        }

        List<Vertex> order = new ArrayList<>(vertices().size());
        while (!q.isEmpty()) {
            Vertex v = q.removeFirst();
            order.add(v);
            for (Vertex w : neighbors(v)) {
                indeg.put(w, indeg.get(w) - 1);
                if (indeg.get(w) == 0) q.addLast(w);
            }
        }

        if (order.size() != vertices().size()) {
            throw new IllegalStateException("graph has a cycle (not a DAG)");
        }
        return order;
    }
}
