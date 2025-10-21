package Graph;

import java.util.*;

public class Bipartite {
    public static void main(String[] args) {
        {
            int G[][] = {{1, 3},
                    {0, 2},
                    {1, 3},
                    {0, 2}};

            // if (isBipartite(G))
            if (isBipartite_DFS(G))

                System.out.println("Yes");
            else
                System.out.println("No");
        }
    }

    //Using BFS - Adj List
    public static boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] colour = new int[n];

        for (int node = 0; node < n; node++) {
            if (colour[node] != 0) {
                continue;
            }

            Queue<Integer> q = new ArrayDeque<>();
            q.add(node);
            colour[node] = 1;

            while (!q.isEmpty()) {
                int cur = q.poll();

                for (int ne : graph[cur]) {
                    if (colour[ne] == 0) {
                        colour[ne] = -colour[cur];
                        q.add(ne);
                    } else if (colour[ne] != -colour[cur]) {
                        return false;
                    }
                }
            }
        }

        return true;
    }

    private static boolean validDFS(int[][] graph, int[] colour, int node, int col) {
        if (colour[node] != 0) {
            return colour[node] == col;
        }
        colour[node] = col;
        for (int j : graph[node]) {
            if (!validDFS(graph, colour, j, -col)) {
                return false;
            }
        }
        return true;
    }

    //Using DFS - Adj List
    public static boolean isBipartite_DFS(int[][] graph) {
        int n = graph.length;
        int[] colour = new int[n];

        for (int i = 0; i < n; i++) {
            if (colour[i] == 0 && !validDFS(graph, colour, i, 1)) {
                return false;
            }
        }
        return true;
    }
}
