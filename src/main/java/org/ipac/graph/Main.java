package org.ipac.graph;

public class Main {
    public static void main(String[] args) {
        Graph g = new Graph();
        Vertex a = new Vertex(1), b = new Vertex(2), c = new Vertex(3);
        g.addEdge(new Edge(a, b));
        g.addEdge(new Edge(b, c));
        var r = new DagLongestPath().longestPathFrom(g, a);
        System.out.println(r); // len=2 path=[V(1), V(2), V(3)]
    }
}
