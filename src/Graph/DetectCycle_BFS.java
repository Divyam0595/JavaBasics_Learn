package Graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class P {
    int node;
    int parent;

    P(int node, int parent) {
        this.node = node;
        this.parent = parent;
    }
}

public class DetectCycle_BFS {
    public static void main(String[] args) {
        int V = 3;
        List<List<Integer>> adj = new ArrayList<>(V);

        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        adj.get(1).add(0);
        adj.get(0).add(1);
        adj.get(0).add(2);
        adj.get(2).add(0);
        adj.get(1).add(2);
        adj.get(2).add(1);

        System.out.println(isCyclic(V, adj) ?
                "Contains cycle" : "No Cycle");

        V = 3;
        List<List<Integer>> adj2 = new ArrayList<>(V);

        for (int i = 0; i < V; i++) {
            adj2.add(new ArrayList<>());
        }

        adj2.get(0).add(1);
        adj2.get(1).add(0);
        adj2.get(1).add(2);
        adj2.get(2).add(1);

        System.out.println(isCyclic(V, adj2) ?
                "Contains Cycle" : "No Cycle");
    }

    //BFS
    static boolean isCyclic(int V, List<List<Integer>> adj) {
        boolean[] visited = new boolean[V];
        for (int i = 0; i < V; i++) visited[i] = false;
        for (int i = 0; i < V; i++) {
            if (visited[i] == false) {
                if (checkCycle(adj, visited, i)) return true;
            }
        }
        return false;

    }

    static boolean checkCycle(List<List<Integer>> adj, boolean[] visited, int first) {
        visited[first] = true;
        Queue<P> q = new LinkedList<>();
        q.add(new P(first, -1));

        while (!q.isEmpty()) {
            int nod = q.peek().node;
            int par = q.peek().parent;

            q.remove();

            for (int i : adj.get(nod)) {
                if (visited[i] == false) {
                    visited[i] = true;
                    q.add(new P(i, nod));
                } else if (par != i) {
                    return true;
                }
            }
        }
        return false;
    }
}
