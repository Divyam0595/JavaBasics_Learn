package Graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BFSofgraph {
    public static void main(String[] args) {
        //Number of nodes/edges
        int v=5;
        List<List<Integer>> adj= new ArrayList<>();

        for(int i=0;i<v;i++){
            adj.add(new ArrayList<>());
        }
        addEdge(adj, 0, 1);
        addEdge(adj, 0, 2);
        addEdge(adj, 1, 2);
        addEdge(adj, 1, 3);
        addEdge(adj, 3, 4);
        addEdge(adj, 2, 4);
        boolean[] visited= new boolean[v];
        bfs(adj,0,visited);
    }

    static void addEdge(List<List<Integer>> adjList,int u,int v){
        adjList.get(u).add(v);
        adjList.get(v).add(u);
    }

    static void bfs(List<List<Integer>> adj, int s, boolean[] visited) {
        Queue<Integer> q= new LinkedList<>();
        q.add(s);
        visited[s]=true;

        while(!q.isEmpty()){
            int node= q.poll();
            System.out.println(node);

            for(int i:adj.get(node)){
                if(visited[i]==false){
                    visited[i]=true;
                    q.add(i);

                }
            }
        }

    }
}
