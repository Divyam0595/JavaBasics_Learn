package Graph;

import java.util.LinkedList;
import java.util.Queue;

public class NumberofEnclaves {
    public static void main(String[] args) {
        int v[][] = {{0, 0, 0},
                {0, 1, 0},
                {1, 1, 1}};


       // System.out.println("Max time incurred: " + numEnclaves(v));
        System.out.println("Max time incurred: "
                + numEnclaves_DFS(v));


    }

    //Multi source BFS
    public static int numEnclaves(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        Queue<Pair> q = new LinkedList<>();
        int[][] visited = new int[n][m];
        int count = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (i == 0 || j == 0 || i == n - 1 || j == m - 1) {
                    if(grid[i][j]==1)
                    q.add(new Pair(i, j));
                    visited[i][j] = 1;
                }
            }
        }

        int[] drow = {-1, 0, 1, 0};
        int[] dcol = {0, 1, 0, -1};
        while (!q.isEmpty()) {
            int row = q.peek().first;
            int col = q.peek().second;
            q.poll();

            for (int i = 0; i < 4; i++) {
                int rows = row + drow[i];
                int cols = col + dcol[i];
                if (rows >= 0 && rows < n && cols >= 0 && cols < m && visited[rows][cols] != 1 && grid[rows][cols] == 1) {
                    q.add(new Pair(rows, cols));
                    visited[rows][cols] = 1;
                }
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (visited[i][j] == 0 && grid[i][j] == 1) {
                    count++;
                }
            }
        }
        return count;
    }
    private static void dfs(int[][] board, int[][] visited, int row, int col, int[] drow, int[] dcol) {
        visited[row][col] = 1;
        for (int i = 0; i < 4; i++) {
            int nrow = row + drow[i];
            int ncol = col + dcol[i];
            if (nrow >= 0 && nrow < board.length && ncol >= 0 && ncol < board[0].length && visited[nrow][ncol] == 0 && board[nrow][ncol] == 1) {
                dfs(board, visited, nrow, ncol, drow, dcol);
            }
        }

    }
    //DFS
    public static int numEnclaves_DFS(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][] visited = new int[n][m];
        int[] drow = {-1, 0, 1, 0};
        int[] dcol = {0, 1, 0, -1};int count=0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (i == 0 || j == 0 || i == n - 1 || j == m - 1) {
                    if(grid[i][j]==1)
                        dfs(grid, visited, i, j, drow, dcol);
                    visited[i][j] = 1;
                }
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (visited[i][j] == 0 && grid[i][j] == 1) {
                    count++;
                }
            }
        }
       return count;
    }
}
