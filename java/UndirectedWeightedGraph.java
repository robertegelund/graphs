import java.util.Map;
import java.util.HashMap;

public class UndirectedWeightedGraph<E extends Comparable<E>> extends UndirectedUnweighted<E> {
    //Hides the superclass' graph field. All inherited methods that use the graph
    //are overridden here, or go through neighbours()
    Map<E, Map<E, Integer>> graph = new HashMap<>();

    @Override
    Iterable<E> neighbours(E u) {
        return graph.get(u).keySet();
    }

    @Override
    void add(E x) {
        if(nodes.containsKey(x.toString())) return;
        nodes.put(x.toString(), x);
        graph.put(x, new HashMap<>());
    }

    @Override
    void remove(E x) {
        if(nodes.remove(x.toString()) == null) return;
        for(Map<E, Integer> neighbours : graph.values()) {
            neighbours.remove(x);
        }
        graph.remove(x);
    }

    //An edge without a given weight gets weight 1
    @Override
    void addEdge(String current, String neighbour) {
        addEdge(current, neighbour, 1);
    }

    void addEdge(String current, String neighbour, int weight) {
        if(!nodes.containsKey(current) || !nodes.containsKey(neighbour)) return;
        E currentNode = getNode(current);
        E neighbourNode = getNode(neighbour);
        graph.get(currentNode).put(neighbourNode, weight);
        graph.get(neighbourNode).put(currentNode, weight);
    }

    Map<E, Integer> dijkstra(E s) {
        Map<E, Integer> dist = new HashMap<>();
        //The queue is ordered by distance (the weight of the relation)
        BinaryHeap<Relation<E, E>> queue = new BinaryHeap<>();
        queue.add(new Relation<E, E>(null, s, 0)); dist.put(s, 0);

        while(queue.size() != 0) {
            Relation<E, E> entry = queue.removeMin();
            E u = entry.child;
            //Skip outdated entries; u has already been reached by a shorter path
            if(entry.weight > dist.get(u)) continue;
            for(E v : graph.get(u).keySet()) {
                int c = dist.get(u) + getWeight(u, v);
                Integer current = dist.get(v);
                if(current == null || c < current) {
                    queue.add(new Relation<E, E>(u, v, c));
                    dist.put(v, c);
                }
            }
        }

        return dist;
    }

    Map<E, Integer> bellmanFord(E s) {
        Map<E, Integer> dist = new HashMap<>();
        dist.put(s, 0);

        for(int i = 1; i < nodes.size(); i++) {
            updateWeights(dist);
        }

        //Unreachable nodes have no distance and are skipped
        for(E u : dist.keySet()) {
            for(E v : graph.get(u).keySet()) {
                int c = dist.get(u) + getWeight(u, v);
                if(c < dist.get(v)) {
                    throw new IllegalArgumentException("The graph contains a negative cycle!");
                }
            }
        }

        return dist;
    }

    Map<E, E> prim(String arbitraryNode) {
        if(!nodes.containsKey(arbitraryNode)) {
            throw new IllegalArgumentException("Unknown node: " + arbitraryNode);
        }
        BinaryHeap<Relation<E, E>> queue = new BinaryHeap<>();
        Map<E, E> parents = new HashMap<>();
        queue.add(new Relation<E, E>(null, nodes.get(arbitraryNode), 0));

        while(queue.size() != 0) {
            Relation<E, E> minEdge = queue.removeMin();
            E child = minEdge.child, parent = minEdge.parent;
            if(!parents.containsKey(child)) {
                parents.put(child, parent);
                for(E neighbour : graph.get(child).keySet()) {
                    queue.add(
                        new Relation<E, E>(child, neighbour, getWeight(child, neighbour))
                    );
                }
            }
        }

        return parents;
    }

    //Relaxes every edge out of a node that has been reached. Nodes without a
    //distance are unreachable (infinitely far away) so far
    void updateWeights(Map<E, Integer> dist) {
        for(E u : graph.keySet()) {
            Integer du = dist.get(u);
            if(du == null) continue;
            for(E v : graph.get(u).keySet()) {
                int c = du + getWeight(u, v);
                Integer current = dist.get(v);
                if(current == null || c < current) {
                    dist.put(v, c);
                }
            }
        }
    }

    int getWeight(E u, E v) {
        return graph.get(u).get(v);
    }

    @Override
    void printStructure() {
        if(nodes.size() == 0) {
            System.out.println("The graph is empty!");
            return;
        }
        for (HashMap.Entry<E, Map<E, Integer>> entry : graph.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }

    public static void main(String[] args) {
        UndirectedWeightedGraph<String> g = new UndirectedWeightedGraph<>();
        g.add("a");
        g.add("b");
        g.add("c");
        g.add("d");
        g.addEdge("a", "b", 3);
        g.addEdge("a", "c", 3);
        g.addEdge("a", "d", 1);
        g.addEdge("b", "c", 2);
        g.addEdge("b", "d", 3);
        g.addEdge("c", "d", 3);
        
        g.printStructure();

        Map<String, String> spenntre = g.prim("a");
        System.out.println("\n A minimal spanning tree: " + spenntre);

        Map<String, Integer> shortestDijk = g.dijkstra(g.nodes.get("a"));
        System.out.println("\n Dijkstra: "+shortestDijk);
        Map<String, Integer> shortestFord = g.bellmanFord(g.nodes.get("a"));
        System.out.println("\n Bellman Ford: "+shortestFord);
        System.out.println();
    }
}
