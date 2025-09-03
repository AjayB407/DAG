package org.ipac.graph;


public record Edge(Vertex from, Vertex to) {
    public Edge {
        if (from == null || to == null) throw new IllegalArgumentException("from/to must be non-null");
        if (from.equals(to)) throw new IllegalArgumentException("self loops not allowed in a DAG");
    }
}
