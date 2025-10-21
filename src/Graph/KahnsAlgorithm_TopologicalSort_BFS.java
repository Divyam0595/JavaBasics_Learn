package Graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class KahnsAlgorithm_TopologicalSort_BFS {
    public static void main(String[] args)
    {
        // Number of nodes
        int n = 6;

        // Edges
        int[][] edges = { { 0, 1 }, { 1, 2 }, { 2, 3 },
                { 4, 5 }, { 5, 1 }, { 5, 2 } };

        // Graph represented as an adjacency list
        List<List<Integer> > adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Constructing adjacency list
        for (int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
        }

        // Performing topological sort
        System.out.println(
                "Topological sorting of the graph: ");
        int[] result = topologicalSort(adj, n);

        // Displaying result
        for (int i : result) {
            System.out.print(i + " ");
        }
    }
    public static int[] topologicalSort(List<List<Integer> > adj, int V){

        int []Indegree= new int[V];
        for(int i=0;i<V;i++){
            for(int j: adj.get(i)){
                Indegree[j]++;
            }
        }
        Queue<Integer>q= new LinkedList<>();
        for(int i=0;i<V;i++){
            if(Indegree[i]==0){
                q.add(i);
            }
        }
        int ans[]= new int[V];
        int k=0;
        while(!q.isEmpty()){
            int node= q.poll();
            ans[k++]= node;

            for(int j: adj.get(node)){
                Indegree[j]--;
                if(Indegree[j]==0){
                    q.add(j);
                }
            }
        }
        return ans;

    }
}
