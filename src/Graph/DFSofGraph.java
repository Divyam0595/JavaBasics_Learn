package Graph;

import java.util.ArrayList;
import java.util.List;

public class DFSofGraph {

        public static void main(String[] args) {
            //Number of nodes/edges
            int v = 5;
            List<List<Integer>> adj = new ArrayList<>();

            for (int i = 0; i < v; i++) {
                adj.add(new ArrayList<>());
            }
            addEdge(adj, 0, 1);
            addEdge(adj, 0, 2);
            addEdge(adj, 0, 4);
            addEdge(adj, 3, 4);


            boolean[] visited= new boolean[v];
            dfs(adj,0,visited);
        }

    static void addEdge(List<List<Integer>> adjList,int u,int v){
        adjList.get(u).add(v);
        adjList.get(v).add(u);
    }

    static void dfs(List<List<Integer>> adj, int s, boolean[] visited) {

            visited[s]= true;
            System.out.println(s);

            for(int i: adj.get(s)){
                if(visited[i]==false){
                    dfs(adj,i,visited);
                }
            }
    }


}
