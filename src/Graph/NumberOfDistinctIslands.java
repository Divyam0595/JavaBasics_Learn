package Graph;

import java.util.ArrayList;
import java.util.HashSet;

public class NumberOfDistinctIslands {
    public static void main(String[] args) {
        int v[][] = {{1, 1, 0, 1, 1},
                    {1, 0, 0, 0, 0},
                    {0, 0, 0, 1, 1},
                    {1, 1, 0, 1, 1}};



        System.out.println("No of distinct islands: " + countDistinctIsland(v));
    }

    public static int countDistinctIsland(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][] visited = new int[n][m];
        HashSet<ArrayList<String>> st = new HashSet<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (visited[i][j] == 0 && grid[i][j] == 1) {
                    ArrayList<String> s = new ArrayList<>();
                    dfs(grid, visited, i, j, i, j, s);
                    st.add(s);
                }
            }
        }
        return st.size();


    }

    public static String toString(int r, int c) {
        return Integer.toString(r) + " " + Integer.toString(c);
    }

    private static void dfs(int[][] grid, int[][] visited, int row, int col,  int irow, int icol, ArrayList<String> s) {

        if (row >= 0 && col >= 0 && row < grid.length && col < grid[0].length && grid[row][col] == 1&& visited[row][col] == 0) {
            visited[row][col] = 1;
            s.add(toString(row-irow  , col-icol ));
            dfs(grid, visited, row - 1, col, irow, icol, s);
            dfs(grid, visited, row + 1, col,  irow, icol, s);
            dfs(grid, visited, row, col + 1,  irow, icol, s);
            dfs(grid, visited, row, col - 1,  irow, icol, s);
        }

    }

}
