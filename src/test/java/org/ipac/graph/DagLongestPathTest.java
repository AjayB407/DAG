package org.ipac.graph;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class DagLongestPathTest {

    @Test
    void chain() {
        Graph g = new Graph();
        Vertex a = new Vertex(1), b = new Vertex(2), c = new Vertex(3);
        g.addEdge(new Edge(a, b));
        g.addEdge(new Edge(b, c));

        var r = new DagLongestPath().longestPathFrom(g, a);
        assertEquals(2, r.lengthEdges);
        assertEquals(List.of(a, b, c), r.path);
    }

    @Test
    void diamond() {
        Graph g = new Graph();
        Vertex a = new Vertex(1), b = new Vertex(2), c = new Vertex(3), d = new Vertex(4);
        g.addEdge(new Edge(a, b));
        g.addEdge(new Edge(a, c));
        g.addEdge(new Edge(b, d));
        g.addEdge(new Edge(c, d));

        var r = new DagLongestPath().longestPathFrom(g, a);
        assertEquals(2, r.lengthEdges);
        assertEquals(d, r.path.get(r.path.size() - 1));
    }

    @Test
    void disconnectedAndOrderIndependence() {
        Graph g = new Graph();
        Vertex a = new Vertex(10), b = new Vertex(20), c = new Vertex(30);
        Vertex x = new Vertex(100), y = new Vertex(200);

        g.addEdge(new Edge(b, c));
        g.addEdge(new Edge(a, b));
        g.addEdge(new Edge(x, y));

        var r = new DagLongestPath().longestPathFrom(g, a);
        assertEquals(2, r.lengthEdges);
        assertEquals(List.of(a, b, c), r.path);
    }

    @Test
    void sourceOnly() {
        Graph g = new Graph();
        Vertex solo = new Vertex(99);
        g.addVertex(solo);

        var r = new DagLongestPath().longestPathFrom(g, solo);
        assertEquals(0, r.lengthEdges);
        assertEquals(List.of(solo), r.path);
    }

    @Test
    void cyclesThrow() {
        Graph g = new Graph();
        Vertex a = new Vertex(1), b = new Vertex(2);
        g.addEdge(new Edge(a, b));
        g.addEdge(new Edge(b, a));

        var ex = assertThrows(IllegalStateException.class,
                () -> new DagLongestPath().longestPathFrom(g, a));
        assertTrue(ex.getMessage().contains("cycle"));
    }
}
