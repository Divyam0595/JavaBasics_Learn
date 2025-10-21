package Graph;

import java.util.ArrayList;
import java.util.List;

public class NoOfProvince {

    //Two approaches
    //1. using Matrix
    //2. using list


    //1. using Matrix
    public int findCircleNum_Matrix(int[][] isConnected) {
        int n = isConnected.length;
        int visited[] = new int[n];
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (visited[i] == 0) {
                dfs(isConnected, i, visited);
                count++;
            }
        }
        return count;
    }

    public void dfs(int[][] isConnected, int i, int visited[]) {
        for (int j = 0; j < isConnected.length; j++) {
            if (visited[j] == 0 && isConnected[i][j] == 1) {
                visited[j] = 1;
                dfs(isConnected, j, visited);
            }
        }
    }


    //2. using list
    public int findCircleNum_list(int[][] isConnected) {
        List<List<Integer>> lt = new ArrayList<>();
        int n = isConnected.length;

        for (int i = 0; i < n; i++) {
            lt.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (isConnected[i][j] == 1 && i != j) {
                    lt.get(i).add(j);
                    lt.get(j).add(i);
                }
            }
        }

        int count = 0;
        int[] visited = new int[lt.size()];

        for (int i = 0; i < lt.size(); i++) {
            if (visited[i] == 0) {
                count++;
                dfs(lt, i, visited);

            }

        }
        return count;
    }

    public void dfs(List<List<Integer>> lt, int i, int visited[]) {
        for (int j :lt.get(i)) {
            if (visited[j] == 0 ) {
                visited[j] = 1;
                dfs(lt, j, visited);
            }
        }
    }


}
