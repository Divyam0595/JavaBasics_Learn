package Graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Stack;

public class TopologicalSort {
    public static void main(String[] args)
    {
        // Number of nodes
        int V = 4;

        // Edges
        List<List<Integer> > edges = new ArrayList<>();
        edges.add(Arrays.asList(0, 1));
        edges.add(Arrays.asList(1, 2));
        edges.add(Arrays.asList(3, 1));
        edges.add(Arrays.asList(3, 2));

        // Graph represented as an adjacency list
        List<List<Integer> > adj = new ArrayList<>(V);
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        for (List<Integer> i : edges) {
            adj.get(i.get(0)).add(i.get(1));
        }

        System.out.println(topologicalSort(adj, V));
    }

    static int[] topologicalSort(List<List<Integer> > adj, int V){
        int n= adj.size();
        boolean visited[] = new boolean[n];
        Stack<Integer>st= new Stack<>();

        for(int i=0;i<n;i++){
            if(!visited[i]){
                dfs(adj,visited,i,st);
            }
        }
        int[]ans= new int[n];
        int k=0;
        while(!st.isEmpty()){
            ans[k++]=st.pop();
        }
        return ans;

    }

    static void dfs(List<List<Integer>> adj,boolean visited[],int i, Stack<Integer>st){
        visited[i]=true;

        for(int j: adj.get(i)){
            if(!visited[j]){
                dfs(adj,visited,j,st);
            }
        }
        st.add(i);

    }
}
