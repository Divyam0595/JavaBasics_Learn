package Graph;

import java.util.ArrayList;
import java.util.List;

public class DetectCycleDFS {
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

    static boolean isCyclic(int V, List<List<Integer>> adj) {
        int[] visited = new int[V];
        for (int i = 0; i < V; i++) {
            if (visited[i] == 0) {
                if(checkCycleDFS(visited,adj,i,-1))return true;
            }
        }return false;
    }
    static boolean checkCycleDFS(int[] visited, List<List<Integer>> adj,int node, int parent) {
        visited[node]=1;
        for(int adjnode: adj.get(node)){
            if(visited[adjnode]==0){
                if(checkCycleDFS(visited,adj,adjnode,node))return true;
            }
            else if(adjnode!=parent){
                return true;
            }

        }
        return false;

    }
}

