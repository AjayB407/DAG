package org.ipac.graph;

import java.util.Objects;

public final class Vertex {
    public final long id;

    public Vertex(long id) { this.id = id; }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Vertex)) return false;
        return id == ((Vertex) o).id;
    }

    @Override public int hashCode() { return Objects.hash(id); }

    @Override public String toString() { return "V(" + id + ")"; }
}

