package Graph;

import java.util.ArrayList;
import java.util.List;

public class FindEventfulSafeStates_DFS {


    public static List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        List<Integer> ans = new ArrayList<>();
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
            for (int j = 0; j < graph[i].length; j++) {
                adj.get(i).add(graph[i][j]);
            }
        }
        boolean vis[] = new boolean[n];
        boolean path[] = new boolean[n];

        for (int k = 0; k < n; k++) {
            if (!vis[k]) {
                dfs(vis, path, k, adj);
            }
        }
        for(int i=0;i<path.length;i++){
            if(!path[i]){
                ans.add(i);
            }
        }

        return ans;
    }
    public static boolean dfs(boolean vis[],boolean path[],int k,List<List<Integer>> adj){
        vis[k]=true;
        path[k]= true;
        for(int i:adj.get(k)){
            if(!vis[i]&& dfs(vis, path, i, adj)){
                return true;
            }
            else if(path[i]){
                return true;
            }
        }
        path[k]=false;
        return false;
    }

}
