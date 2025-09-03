package org.ipac.graph;

import java.util.*;


public class DagLongestPath {

    public static final class Result {
        public final int lengthEdges;     // number of edges
        public final List<Vertex> path;   // vertices from source to farthest

        Result(int lengthEdges, List<Vertex> path) {
            this.lengthEdges = lengthEdges;
            this.path = path;
        }

        @Override public String toString() {
            return "len=" + lengthEdges + " path=" + path;
        }
    }

    public Result longestPathFrom(Graph g, Vertex source) {
        if (!g.vertices().contains(source)) {
            throw new IllegalArgumentException("source not in graph: " + source);
        }

        List<Vertex> topo = g.topologicalOrderOrThrow();

        Map<Vertex, Integer> idx = new HashMap<>();
        for (int i = 0; i < topo.size(); i++) idx.put(topo.get(i), i);

        final int NEG_INF = Integer.MIN_VALUE / 4;
        Map<Vertex, Integer> dist = new HashMap<>();
        Map<Vertex, Vertex> parent = new HashMap<>();
        for (Vertex v : g.vertices()) dist.put(v, NEG_INF);
        dist.put(source, 0);

        // Relax forward from the source position.
        for (int i = idx.get(source); i < topo.size(); i++) {
            Vertex u = topo.get(i);
            if (dist.get(u) == NEG_INF) continue; // unreachable from source
            for (Vertex v : g.neighbors(u)) {
                int cand = dist.get(u) + 1;
                if (cand > dist.get(v)) {
                    dist.put(v, cand);
                    parent.put(v, u);
                }
            }
        }

        // Pick farthest reachable; if none, it's just the source.
        int best = 0;
        Vertex far = source;
        for (Map.Entry<Vertex, Integer> e : dist.entrySet()) {
            int d = e.getValue();
            if (d > best) {
                best = d;
                far = e.getKey();
            }
        }

        // Rebuild path
        LinkedList<Vertex> path = new LinkedList<>();
        for (Vertex cur = far; cur != null; cur = parent.get(cur)) path.addFirst(cur);

        return new Result(best, path);
    }
}
