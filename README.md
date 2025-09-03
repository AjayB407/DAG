# Answers with the Coding Exercise

## Does the solution work for larger graphs?
Yeah, it should. The algorithm is linear in the number of vertices plus edges, so it can handle pretty big DAGs without much trouble. I didn’t test on a million nodes, but the approach is standard and should scale. The main thing to watch is memory, since everything is stored in adjacency lists and maps.

---

## Can you think of any optimizations?
A few small ones:
- Right now topo sort uses a queue, so it’s already **O(V + E)**. If strict determinism isn’t needed, I can swap the priority queue for an `ArrayDeque` to simplify.
- If the graph is reused for multiple queries (different start nodes), I could compute the topo order once and reuse it instead of recalculating each time.
- For really large graphs, using primitive collections (like **fastutil**) would cut down on GC overhead and memory usage.

---

## What’s the computational complexity of your solution?
- **Topological sort:** O(V + E)  
- **Dynamic programming step:** O(V + E)  
- **Overall:** O(V + E) time, O(V + E) space

---

## Are there any unusual cases that aren’t handled?
- If the input has a cycle, the code throws an exception (since a DAG shouldn’t have cycles anyway).  
- Duplicate edges don’t break anything, but they don’t add value either.  
- If the source node has no outgoing edges, the “longest path” is just the source itself with length 0.  


# Longest Path in a DAG

This repo has my solution for the coding exercise about finding the longest path from a given vertex in a directed acyclic graph (DAG).  

The idea is: you give me a graph (nodes + edges) and a starting point, and the program figures out the longest chain of nodes you can follow in that direction.

---

## How I solved it

- I used a **topological sort** (Kahn’s algorithm). That gives me an order where all edges go forward.  
- Then I did a simple **dynamic programming step**: go through that order, and for each node, try to extend the path to its neighbors.  
- I kept a `parent` map so I can rebuild the actual path at the end.  
- If the graph isn’t really a DAG (has a cycle), I throw an exception so it’s clear something’s wrong.

---

## Running it

It’s a Maven project (Java 17).  
You can run tests with:

```bash
mvn test


