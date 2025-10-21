package Graph;

import java.util.ArrayList;
import java.util.List;

public class DetectCycleInDirectedGraph_DFS {
    public static void main(String[] args) {
        int V = 4;
        List<List<Integer>> adj = new ArrayList<>();

        // Initialize adjacency list
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        // Adding edges to the graph
        adj.get(0).add(1);
        adj.get(1).add(2);
        adj.get(2).add(0);
        adj.get(2).add(3);
        adj.get(3).add(3);

        // Function call
        if (isCyclic(adj)) {
            System.out.println("Contains cycle");
        } else {
            System.out.println("No Cycle");
        }
    }

    public static boolean isCyclic(List<List<Integer>> adj){
        int n= adj.size();
        int visited[]= new int[n];
        int pathVisit[]= new int[n];

        for(int i=0;i<n;i++){
            if(visited[i]==0&&dfs(adj,visited,pathVisit,i)==true){
                return true;
            }
        }
        return false;
    }
    public static boolean dfs(List<List<Integer>> adj,int visited[],int pathVisit[], int i){
        visited[i]=1;
        pathVisit[i]=1;

        for(int j: adj.get(i)){
            //visited==0
            if(visited[i]==0&&dfs(adj,visited,pathVisit,j)==true){
                return true;
            }
            //when visited=1, pathvisit=1
            else if(pathVisit[i]==1){
                return true;
            }
        }

        pathVisit[i]=0;
        return false;
    }

}
